package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class f40 extends yj9 {
    public final e40 H;
    public final e40 I;
    public long J;
    public final float K;
    public final a50 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public f40(a50 a50Var, Activity activity, float f) {
        super(activity);
        this.L = a50Var;
        this.K = f;
        this.w = 0;
        this.H = new e40(this, (byte) 0);
        this.I = new e40(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f40.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
