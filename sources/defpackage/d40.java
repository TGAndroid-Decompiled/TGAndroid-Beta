package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class d40 extends tj9 {
    public final c40 H;
    public final c40 I;
    public long J;
    public final float K;
    public final y40 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public d40(y40 y40Var, Activity activity, float f) {
        super(activity);
        this.L = y40Var;
        this.K = f;
        this.w = 0;
        this.H = new c40(this, (byte) 0);
        this.I = new c40(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d40.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
