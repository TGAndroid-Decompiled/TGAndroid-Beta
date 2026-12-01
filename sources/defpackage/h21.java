package defpackage;

import android.animation.ObjectAnimator;
public final class h21 implements k21 {
    public long a;

    public h21(z77 z77Var) {
        this.a = z77.B0(z77Var.k);
        z77Var.e1();
    }

    public final boolean a(cm6 cm6Var) {
        if (cm6Var.b == this.a && cm5.c(cm6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(l21 l21Var, v11 v11Var, gs0 gs0Var, w52 w52Var) {
        l21Var.setInOutOffset(l21Var.getMeasuredHeight());
        w52Var.accept(Float.valueOf(l21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(l21Var, l21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(lu3.d);
        ofFloat.addListener(new v5(v11Var, gs0Var, false, (byte) 5));
        ofFloat.addUpdateListener(new kk(w52Var, l21Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void v(l21 l21Var, v11 v11Var, w11 w11Var, fw fwVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(l21Var, l21.IN_OUT_OFFSET_Y2, l21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(lu3.c);
        ofFloat.addListener(new v5(v11Var, w11Var, false, (byte) 6));
        ofFloat.addUpdateListener(new kk(fwVar, l21Var, (byte) 4));
        ofFloat.start();
    }
}
