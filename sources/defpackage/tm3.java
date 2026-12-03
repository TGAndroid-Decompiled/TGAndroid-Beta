package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final od9 b;
    public final mh3 c;
    public final qj3 d;

    public tm3(qj3 qj3Var, od9 od9Var, mh3 mh3Var, byte b) {
        this.a = b;
        this.d = qj3Var;
        this.b = od9Var;
        this.c = mh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od9 od9Var = this.b;
        qj3 qj3Var = this.d;
        mh3 mh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                mh3Var.setClipProgress(0.0f);
                mh3Var.setElevation(0.0f);
                qj3Var.d(od9Var);
                qj3Var.x.remove(od9Var);
                qj3Var.A();
                return;
            default:
                animator.removeAllListeners();
                mh3Var.setClipProgress(0.0f);
                mh3Var.setElevation(0.0f);
                qj3Var.d(od9Var);
                qj3Var.x.remove(od9Var);
                qj3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        qj3 qj3Var = this.d;
        switch (b) {
            case 0:
                qj3Var.y();
                return;
            default:
                qj3Var.y();
                return;
        }
    }
}
