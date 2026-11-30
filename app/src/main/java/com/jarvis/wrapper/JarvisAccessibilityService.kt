package com.jarvis.wrapper

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class JarvisAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}

    companion object {
        fun getActiveScreenText(node: AccessibilityNodeInfo?): String {
            if (node == null) return ""
            val sb = StringBuilder()
            if (node.text != null) sb.append(node.text).append(" ")
            for (i in 0 until node.childCount) {
                sb.append(getActiveScreenText(node.getChild(i)))
            }
            return sb.toString()
        }
    }
}
