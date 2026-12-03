package defpackage;

import android.animation.ObjectAnimator;
public final class t21 implements w21 {
    public long a;

    public t21(s87 s87Var) {
        this.a = s87.B0(s87Var.k);
        s87Var.e1();
    }

    public final boolean a(vm6 vm6Var) {
        if (vm6Var.b == this.a && wm5.c(vm6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(x21 x21Var, h21 h21Var, ss0 ss0Var, j62 j62Var) {
        x21Var.setInOutOffset(x21Var.getMeasuredHeight());
        j62Var.accept(Float.valueOf(x21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x21Var, x21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(fv3.d);
        ofFloat.addListener(new v5(h21Var, ss0Var, false, (byte) 5));
        ofFloat.addUpdateListener(new sk(j62Var, x21Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void q(x21 x21Var, h21 h21Var, i21 i21Var, sw swVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x21Var, x21.IN_OUT_OFFSET_Y2, x21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(fv3.c);
        ofFloat.addListener(new v5(h21Var, i21Var, false, (byte) 6));
        ofFloat.addUpdateListener(new sk(swVar, x21Var, (byte) 4));
        ofFloat.start();
    }
}
