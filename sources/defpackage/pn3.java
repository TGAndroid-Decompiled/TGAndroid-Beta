package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final fh9 b;
    public final ki3 c;
    public final nk3 d;

    public pn3(nk3 nk3Var, fh9 fh9Var, ki3 ki3Var, byte b) {
        this.a = b;
        this.d = nk3Var;
        this.b = fh9Var;
        this.c = ki3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fh9 fh9Var = this.b;
        nk3 nk3Var = this.d;
        ki3 ki3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(fh9Var);
                nk3Var.x.remove(fh9Var);
                nk3Var.A();
                return;
            default:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(fh9Var);
                nk3Var.x.remove(fh9Var);
                nk3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        nk3 nk3Var = this.d;
        switch (b) {
            case 0:
                nk3Var.y();
                return;
            default:
                nk3Var.y();
                return;
        }
    }
}
