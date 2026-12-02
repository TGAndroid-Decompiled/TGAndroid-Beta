package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class k20 extends o79 {
    public final j20 E;
    public final j20 F;
    public long G;
    public final float H;
    public final f30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public k20(f30 f30Var, Activity activity, float f) {
        super(activity);
        this.I = f30Var;
        this.H = f;
        this.w = 0;
        this.E = new j20(this, (byte) 0);
        this.F = new j20(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
