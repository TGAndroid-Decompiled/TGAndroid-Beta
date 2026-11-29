package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xa9 b;
    public final xg3 c;
    public final zi3 d;

    public dm3(zi3 zi3Var, xa9 xa9Var, xg3 xg3Var, byte b) {
        this.a = b;
        this.d = zi3Var;
        this.b = xa9Var;
        this.c = xg3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xa9 xa9Var = this.b;
        zi3 zi3Var = this.d;
        xg3 xg3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                xg3Var.setClipProgress(0.0f);
                xg3Var.setElevation(0.0f);
                zi3Var.d(xa9Var);
                zi3Var.x.remove(xa9Var);
                zi3Var.A();
                return;
            default:
                animator.removeAllListeners();
                xg3Var.setClipProgress(0.0f);
                xg3Var.setElevation(0.0f);
                zi3Var.d(xa9Var);
                zi3Var.x.remove(xa9Var);
                zi3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        zi3 zi3Var = this.d;
        switch (b) {
            case 0:
                zi3Var.y();
                return;
            default:
                zi3Var.y();
                return;
        }
    }
}
