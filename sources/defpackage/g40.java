package defpackage;

import android.app.Activity;
import android.view.accessibility.AccessibilityNodeInfo;
public final class g40 extends yi9 {
    public final a50 H;
    public float r;
    public float s;
    public boolean w;
    public final o1 x;
    public final float y;

    public g40(a50 a50Var, Activity activity, float f) {
        super(activity);
        this.H = a50Var;
        this.y = f;
        this.x = new o1(this, (byte) 4);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g40.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
