package defpackage;

import android.animation.ObjectAnimator;
public final class e31 implements h31 {
    public long a;

    public e31(pa7 pa7Var) {
        this.a = pa7.B0(pa7Var.k);
        pa7Var.f1();
    }

    @Override
    public final void C(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, i31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(pv3.c);
        ofFloat.addListener(new v5(s21Var, t21Var, false, (byte) 7));
        ofFloat.addUpdateListener(new fl(dxVar, i31Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(to6 to6Var) {
        if (to6Var.b == this.a && po5.c(to6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(i31 i31Var, s21 s21Var, ct0 ct0Var, s62 s62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        s62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(pv3.d);
        ofFloat.addListener(new v5(s21Var, ct0Var, false, (byte) 6));
        ofFloat.addUpdateListener(new fl(s62Var, i31Var, (byte) 5));
        ofFloat.start();
    }
}
