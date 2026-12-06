package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class r20 extends g99 {
    public final l30 E;
    public float r;
    public float s;
    public boolean w;
    public final p1 x;
    public final float y;

    public r20(l30 l30Var, Activity activity, float f) {
        super(activity);
        this.E = l30Var;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
