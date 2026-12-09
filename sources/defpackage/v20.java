package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class v20 extends la9 {
    public final u20 E;
    public final u20 F;
    public long G;
    public final float H;
    public final q30 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    public v20(q30 q30Var, Activity activity, float f) {
        super(activity);
        this.I = q30Var;
        this.H = f;
        this.w = 0;
        this.E = new u20(this, (byte) 0);
        this.F = new u20(this, (byte) 1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v20.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
