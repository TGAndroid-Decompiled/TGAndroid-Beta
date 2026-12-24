package defpackage;

import android.animation.ObjectAnimator;
public final class b31 implements e31 {
    public long a;

    public b31(fc7 fc7Var) {
        this.a = fc7.E0(fc7Var.k);
        fc7Var.i1();
    }

    public final boolean a(hq6 hq6Var) {
        if (hq6Var.b == this.a && zp5.c(hq6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(f31 f31Var, p21 p21Var, ys0 ys0Var, j62 j62Var) {
        f31Var.setInOutOffset(f31Var.getMeasuredHeight());
        j62Var.accept(Float.valueOf(f31Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f31Var, f31.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(fw3.d);
        ofFloat.addListener(new v5((Runnable) p21Var, (Runnable) ys0Var, (byte) 6));
        ofFloat.addUpdateListener(new fl(j62Var, f31Var, (byte) 5));
        ofFloat.start();
    }

    @Override
    public final void m(f31 f31Var, p21 p21Var, q21 q21Var, dx dxVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f31Var, f31.IN_OUT_OFFSET_Y2, f31Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(fw3.c);
        ofFloat.addListener(new v5((Runnable) p21Var, (Runnable) q21Var, (byte) 7));
        ofFloat.addUpdateListener(new fl(dxVar, f31Var, (byte) 4));
        ofFloat.start();
    }
}
