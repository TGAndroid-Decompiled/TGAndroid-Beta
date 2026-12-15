package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class u20 extends gb9 {
    public final t20 E;
    public final t20 F;
    public long G;
    public final float H;
    public final p30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public u20(p30 p30Var, Activity activity, float f) {
        super(activity);
        this.I = p30Var;
        this.H = f;
        this.w = 0;
        this.E = new t20(this, (byte) 0);
        this.F = new t20(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
