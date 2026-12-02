package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ck5 extends AnimatorListenerAdapter {
    public final byte a;
    public final gk5 b;

    public ck5(gk5 gk5Var, byte b) {
        this.a = b;
        this.b = gk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                gk5Var.d = null;
                rc5 rc5Var = new rc5(this, (byte) 10);
                gk5Var.e = rc5Var;
                ol.e3(rc5Var, gk5Var.w);
                return;
            default:
                gk5Var.setVisibility(4);
                gk5Var.c = null;
                gk5Var.d = null;
                return;
        }
    }
}
