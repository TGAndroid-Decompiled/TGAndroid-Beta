package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class e30 extends ei9 {
    public final d30 H;
    public final d30 I;
    public long J;
    public final float K;
    public final z30 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public e30(z30 z30Var, Activity activity, float f) {
        super(activity);
        this.L = z30Var;
        this.K = f;
        this.w = 0;
        this.H = new d30(this, (byte) 0);
        this.I = new d30(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e30.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
