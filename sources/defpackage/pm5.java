package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final tm5 b;

    public pm5(tm5 tm5Var, byte b) {
        this.a = b;
        this.b = tm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tm5 tm5Var = this.b;
        switch (b) {
            case 0:
                tm5Var.d = null;
                ub5 ub5Var = new ub5(this, (byte) 13);
                tm5Var.e = ub5Var;
                bm.g3(ub5Var, tm5Var.w);
                return;
            default:
                tm5Var.setVisibility(4);
                tm5Var.c = null;
                tm5Var.d = null;
                return;
        }
    }
}
