package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class q20 extends g99 {
    public final p20 E;
    public final p20 F;
    public long G;
    public final float H;
    public final l30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public q20(l30 l30Var, Activity activity, float f) {
        super(activity);
        this.I = l30Var;
        this.H = f;
        this.w = 0;
        this.E = new p20(this, (byte) 0);
        this.F = new p20(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
