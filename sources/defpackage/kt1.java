package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class kt1 extends ne9 {
    public final int[] q1;
    public ValueAnimator r1;
    public boolean s1;
    public final yv1 t1;

    public kt1(yv1 yv1Var, yv1 yv1Var2, Activity activity, int i, ule uleVar) {
        super(3, i, uleVar, activity, yv1Var2);
        this.t1 = yv1Var;
        this.q1 = new int[2];
        this.s1 = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        aVar = ((e) this.t1).actionBar;
        r7 i6 = aVar.v(null).i(28);
        if (i6 != null) {
            int[] iArr = this.q1;
            getLocationInWindow(iArr);
            float x = getX();
            float width = getWidth() + x;
            i6.getLocationInWindow(iArr);
            float width2 = (i6.getWidth() / 2.0f) + iArr[0];
            int M = nm.M(20.0f);
            boolean z2 = fj6.a0;
            if (z2) {
                i5 = -1;
            } else {
                i5 = 1;
            }
            float f = width2 + (M * i5);
            boolean z3 = this.s1;
            if (z2) {
                q(!z3, f - x);
            } else {
                q(!z3, f - width);
            }
            this.s1 = false;
        }
    }

    public final void q(boolean z, float f) {
        ValueAnimator valueAnimator = this.r1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r1 = null;
        }
        if (!z) {
            setBubbleOffset(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y0, f);
        this.r1 = ofFloat;
        ofFloat.addUpdateListener(new jt1(this, (byte) 0));
        this.r1.setInterpolator(i63.h);
        this.r1.setDuration(420L);
        this.r1.start();
    }
}
