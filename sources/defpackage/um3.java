package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class um3 extends AnimatorListenerAdapter {
    public final byte a;
    public final pd9 b;
    public final nh3 c;
    public final rj3 d;

    public um3(rj3 rj3Var, pd9 pd9Var, nh3 nh3Var, byte b) {
        this.a = b;
        this.d = rj3Var;
        this.b = pd9Var;
        this.c = nh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd9 pd9Var = this.b;
        rj3 rj3Var = this.d;
        nh3 nh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                nh3Var.setClipProgress(0.0f);
                nh3Var.setElevation(0.0f);
                rj3Var.d(pd9Var);
                rj3Var.x.remove(pd9Var);
                rj3Var.A();
                return;
            default:
                animator.removeAllListeners();
                nh3Var.setClipProgress(0.0f);
                nh3Var.setElevation(0.0f);
                rj3Var.d(pd9Var);
                rj3Var.x.remove(pd9Var);
                rj3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        rj3 rj3Var = this.d;
        switch (b) {
            case 0:
                rj3Var.y();
                return;
            default:
                rj3Var.y();
                return;
        }
    }
}
