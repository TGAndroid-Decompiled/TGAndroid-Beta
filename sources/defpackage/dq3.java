package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dq3 extends AnimatorListenerAdapter {
    public final byte a;
    public final co9 b;
    public final yk3 c;
    public final an3 d;

    public dq3(an3 an3Var, co9 co9Var, yk3 yk3Var, byte b) {
        this.a = b;
        this.d = an3Var;
        this.b = co9Var;
        this.c = yk3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        co9 co9Var = this.b;
        an3 an3Var = this.d;
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                yk3Var.setClipProgress(0.0f);
                yk3Var.setElevation(0.0f);
                an3Var.d(co9Var);
                an3Var.x.remove(co9Var);
                an3Var.A();
                return;
            default:
                animator.removeAllListeners();
                yk3Var.setClipProgress(0.0f);
                yk3Var.setElevation(0.0f);
                an3Var.d(co9Var);
                an3Var.x.remove(co9Var);
                an3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        an3 an3Var = this.d;
        switch (b) {
            case 0:
                an3Var.y();
                return;
            default:
                an3Var.y();
                return;
        }
    }
}
