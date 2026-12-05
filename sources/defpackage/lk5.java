package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pk5 b;

    public lk5(pk5 pk5Var, byte b) {
        this.a = b;
        this.b = pk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pk5 pk5Var = this.b;
        switch (b) {
            case 0:
                pk5Var.d = null;
                xc5 xc5Var = new xc5(this, (byte) 11);
                pk5Var.e = xc5Var;
                pl.f3(xc5Var, pk5Var.w);
                return;
            default:
                pk5Var.setVisibility(4);
                pk5Var.c = null;
                pk5Var.d = null;
                return;
        }
    }
}
