package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class di5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fi5 b;

    public di5(fi5 fi5Var, byte b) {
        this.a = b;
        this.b = fi5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fi5 fi5Var = this.b;
        switch (b) {
            case 0:
                if (fi5Var.c0 == animator) {
                    fi5Var.c0 = null;
                    fi5Var.b();
                    return;
                }
                return;
            default:
                if (fi5Var.b0 == animator) {
                    fi5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ei5 ei5Var = this.b.a0;
                if (ei5Var != null) {
                    ((zh8) ei5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
