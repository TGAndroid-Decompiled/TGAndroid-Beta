package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class l20 extends x89 {
    public final k20 E;
    public final k20 F;
    public long G;
    public final float H;
    public final g30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public l20(g30 g30Var, Activity activity, float f) {
        super(activity);
        this.I = g30Var;
        this.H = f;
        this.w = 0;
        this.E = new k20(this, (byte) 0);
        this.F = new k20(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
