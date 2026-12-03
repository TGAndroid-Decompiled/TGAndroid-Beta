package defpackage;

import android.animation.ObjectAnimator;
public final class u21 implements x21 {
    public long a;

    public u21(u87 u87Var) {
        this.a = u87.B0(u87Var.k);
        u87Var.f1();
    }

    public final boolean a(xm6 xm6Var) {
        if (xm6Var.b == this.a && ym5.c(xm6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, k62 k62Var) {
        y21Var.setInOutOffset(y21Var.getMeasuredHeight());
        k62Var.accept(Float.valueOf(y21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y21Var, y21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(gv3.d);
        ofFloat.addListener(new v5(i21Var, ts0Var, false, (byte) 5));
        ofFloat.addUpdateListener(new tk(k62Var, y21Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void q(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y21Var, y21.IN_OUT_OFFSET_Y2, y21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(gv3.c);
        ofFloat.addListener(new v5(i21Var, j21Var, false, (byte) 6));
        ofFloat.addUpdateListener(new tk(twVar, y21Var, (byte) 4));
        ofFloat.start();
    }
}
