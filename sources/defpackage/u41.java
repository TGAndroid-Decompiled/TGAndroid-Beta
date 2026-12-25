package defpackage;

import android.animation.ObjectAnimator;
public final class u41 implements x41 {
    public long a;

    public u41(qh7 qh7Var) {
        this.a = qh7.E0(qh7Var.k);
        qh7Var.i1();
    }

    public final boolean a(gw6 gw6Var) {
        if (gw6Var.b == this.a && jv5.c(gw6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void g(y41 y41Var, i41 i41Var, pu0 pu0Var, m82 m82Var) {
        y41Var.setInOutOffset(y41Var.getMeasuredHeight());
        m82Var.accept(Float.valueOf(y41Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y41Var, y41.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(xz3.d);
        ofFloat.addListener(new v5((Runnable) i41Var, (Runnable) pu0Var, (byte) 6));
        ofFloat.addUpdateListener(new gm(m82Var, y41Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void p(y41 y41Var, i41 i41Var, j41 j41Var, gy gyVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y41Var, y41.IN_OUT_OFFSET_Y2, y41Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(xz3.c);
        ofFloat.addListener(new v5((Runnable) i41Var, (Runnable) j41Var, (byte) 7));
        ofFloat.addUpdateListener(new gm(gyVar, y41Var, (byte) 4));
        ofFloat.start();
    }
}
