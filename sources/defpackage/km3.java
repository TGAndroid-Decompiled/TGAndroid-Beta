package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class km3 extends AnimatorListenerAdapter {
    public final byte a;
    public final rc9 b;
    public final hh3 c;
    public final kj3 d;

    public km3(kj3 kj3Var, rc9 rc9Var, hh3 hh3Var, byte b) {
        this.a = b;
        this.d = kj3Var;
        this.b = rc9Var;
        this.c = hh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rc9 rc9Var = this.b;
        kj3 kj3Var = this.d;
        hh3 hh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                hh3Var.setClipProgress(0.0f);
                hh3Var.setElevation(0.0f);
                kj3Var.d(rc9Var);
                kj3Var.x.remove(rc9Var);
                kj3Var.A();
                return;
            default:
                animator.removeAllListeners();
                hh3Var.setClipProgress(0.0f);
                hh3Var.setElevation(0.0f);
                kj3Var.d(rc9Var);
                kj3Var.x.remove(rc9Var);
                kj3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        kj3 kj3Var = this.d;
        switch (b) {
            case 0:
                kj3Var.y();
                return;
            default:
                kj3Var.y();
                return;
        }
    }
}
