package defpackage;

import android.animation.ObjectAnimator;
public final class d31 implements g31 {
    public long a;

    public d31(z77 z77Var) {
        this.a = z77.E0(z77Var.k);
        z77Var.j1();
    }

    public final boolean a(ym6 ym6Var) {
        if (ym6Var.b == this.a && lm5.c(ym6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void h(h31 h31Var, r21 r21Var, ct0 ct0Var, e52 e52Var) {
        h31Var.setInOutOffset(h31Var.getMeasuredHeight());
        e52Var.accept(Float.valueOf(h31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(h31Var, h31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(dv3.d);
        ofFloat.addListener(new w5((Runnable) r21Var, (Runnable) ct0Var, (byte) 6));
        ofFloat.addUpdateListener(new tl(e52Var, h31Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void l0(h31 h31Var, r21 r21Var, s21 s21Var, lx lxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(h31Var, h31.IN_OUT_OFFSET_Y2, h31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(dv3.c);
        ofFloat.addListener(new w5((Runnable) r21Var, (Runnable) s21Var, (byte) 7));
        ofFloat.addUpdateListener(new tl(lxVar, h31Var, (byte) 4));
        ofFloat.start();
    }
}
