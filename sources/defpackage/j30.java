package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class j30 extends d79 {
    public final i30 H;
    public final i30 I;
    public long J;
    public final float K;
    public final e40 L;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public j30(e40 e40Var, Activity activity, float f) {
        super(activity);
        this.L = e40Var;
        this.K = f;
        this.w = 0;
        this.H = new i30(this, (byte) 0);
        this.I = new i30(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j30.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
