package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class um5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ym5 b;

    public um5(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                ym5Var.d = null;
                ra5 ra5Var = new ra5(this, (byte) 14);
                ym5Var.e = ra5Var;
                bm.g3(ra5Var, ym5Var.w);
                return;
            default:
                ym5Var.setVisibility(4);
                ym5Var.c = null;
                ym5Var.d = null;
                return;
        }
    }
}
