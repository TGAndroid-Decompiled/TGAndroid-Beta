package defpackage;

import android.animation.ObjectAnimator;
public final class o31 implements r31 {
    public long a;

    public o31(xa7 xa7Var) {
        this.a = xa7.E0(xa7Var.k);
        xa7Var.j1();
    }

    @Override
    public final void I(s31 s31Var, c31 c31Var, d31 d31Var, px pxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(s31Var, s31.IN_OUT_OFFSET_Y2, s31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(sw3.c);
        ofFloat.addListener(new u5((Runnable) c31Var, (Runnable) d31Var, (byte) 7));
        ofFloat.addUpdateListener(new rl(pxVar, s31Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(up6 up6Var) {
        if (up6Var.b == this.a && pp5.c(up6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(s31 s31Var, c31 c31Var, nt0 nt0Var, h62 h62Var) {
        s31Var.setInOutOffset(s31Var.getMeasuredHeight());
        h62Var.accept(Float.valueOf(s31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(s31Var, s31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(sw3.d);
        ofFloat.addListener(new u5((Runnable) c31Var, (Runnable) nt0Var, (byte) 6));
        ofFloat.addUpdateListener(new rl(h62Var, s31Var, (byte) 5));
        ofFloat.start();
    }
}
