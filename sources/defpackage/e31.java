package defpackage;

import android.animation.ObjectAnimator;
public final class e31 implements h31 {
    public long a;

    public e31(ca7 ca7Var) {
        this.a = ca7.B0(ca7Var.k);
        ca7Var.f1();
    }

    @Override
    public final void H(i31 i31Var, s21 s21Var, t21 t21Var, cx cxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, i31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(nv3.c);
        ofFloat.addListener(new v5(s21Var, t21Var, false, (byte) 7));
        ofFloat.addUpdateListener(new el(cxVar, i31Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(so6 so6Var) {
        if (so6Var.b == this.a && oo5.c(so6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        p62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(nv3.d);
        ofFloat.addListener(new v5(s21Var, ct0Var, false, (byte) 6));
        ofFloat.addUpdateListener(new el(p62Var, i31Var, (byte) 5));
        ofFloat.start();
    }
}
