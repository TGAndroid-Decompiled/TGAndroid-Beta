package defpackage;

import android.animation.ObjectAnimator;
public final class e31 implements h31 {
    public long a;

    public e31(db7 db7Var) {
        this.a = db7.B0(db7Var.k);
        db7Var.f1();
    }

    public final boolean a(sp6 sp6Var) {
        if (sp6Var.b == this.a && op5.c(sp6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        p62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(ew3.d);
        ofFloat.addListener(new v5((Runnable) s21Var, (Runnable) ct0Var, (byte) 6));
        ofFloat.addUpdateListener(new fl(p62Var, i31Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(i31Var, i31.IN_OUT_OFFSET_Y2, i31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(ew3.c);
        ofFloat.addListener(new v5((Runnable) s21Var, (Runnable) t21Var, (byte) 7));
        ofFloat.addUpdateListener(new fl(dxVar, i31Var, (byte) 4));
        ofFloat.start();
    }
}
