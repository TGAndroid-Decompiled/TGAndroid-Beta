package defpackage;

import android.animation.ObjectAnimator;
public final class q41 implements t41 {
    public long a;

    public q41(vh7 vh7Var) {
        this.a = vh7.E0(vh7Var.k);
        vh7Var.i1();
    }

    public final boolean a(cw6 cw6Var) {
        if (cw6Var.b == this.a && ev5.c(cw6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(u41 u41Var, e41 e41Var, lu0 lu0Var, h82 h82Var) {
        u41Var.setInOutOffset(u41Var.getMeasuredHeight());
        h82Var.accept(Float.valueOf(u41Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u41Var, u41.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(tz3.d);
        ofFloat.addListener(new v5((Runnable) e41Var, (Runnable) lu0Var, (byte) 6));
        ofFloat.addUpdateListener(new em(h82Var, u41Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void m(u41 u41Var, e41 e41Var, f41 f41Var, ey eyVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u41Var, u41.IN_OUT_OFFSET_Y2, u41Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(tz3.c);
        ofFloat.addListener(new v5((Runnable) e41Var, (Runnable) f41Var, (byte) 7));
        ofFloat.addUpdateListener(new em(eyVar, u41Var, (byte) 4));
        ofFloat.start();
    }
}
