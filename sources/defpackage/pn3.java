package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final eh9 b;
    public final ki3 c;
    public final nk3 d;

    public pn3(nk3 nk3Var, eh9 eh9Var, ki3 ki3Var, byte b) {
        this.a = b;
        this.d = nk3Var;
        this.b = eh9Var;
        this.c = ki3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eh9 eh9Var = this.b;
        nk3 nk3Var = this.d;
        ki3 ki3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(eh9Var);
                nk3Var.x.remove(eh9Var);
                nk3Var.A();
                return;
            default:
                animator.removeAllListeners();
                ki3Var.setClipProgress(0.0f);
                ki3Var.setElevation(0.0f);
                nk3Var.d(eh9Var);
                nk3Var.x.remove(eh9Var);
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
