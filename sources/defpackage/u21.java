package defpackage;

import android.animation.ObjectAnimator;
public final class u21 implements x21 {
    public long a;

    public u21(e97 e97Var) {
        this.a = e97.B0(e97Var.k);
        e97Var.f1();
    }

    @Override
    public final void D(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y21Var, y21.IN_OUT_OFFSET_Y2, y21Var.getHeight());
        ofFloat.setDuration(175L);
        ofFloat.setInterpolator(hv3.c);
        ofFloat.addListener(new v5(i21Var, j21Var, false, (byte) 6));
        ofFloat.addUpdateListener(new tk(twVar, y21Var, (byte) 4));
        ofFloat.start();
    }

    public final boolean a(hn6 hn6Var) {
        if (hn6Var.b == this.a && fn5.c(hn6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, j62 j62Var) {
        y21Var.setInOutOffset(y21Var.getMeasuredHeight());
        j62Var.accept(Float.valueOf(y21Var.getTranslationY()));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y21Var, y21.IN_OUT_OFFSET_Y2, 0.0f);
        ofFloat.setDuration(this.a);
        ofFloat.setInterpolator(hv3.d);
        ofFloat.addListener(new v5(i21Var, ts0Var, false, (byte) 5));
        ofFloat.addUpdateListener(new tk(j62Var, y21Var, (byte) 5));
        ofFloat.start();
    }
}
