package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class v20 extends hb9 {
    public final p30 E;
    public float r;
    public float s;
    public boolean w;
    public final p1 x;
    public final float y;

    public v20(p30 p30Var, Activity activity, float f) {
        super(activity);
        this.E = p30Var;
        this.y = f;
        this.x = new p1(this, (byte) 4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
