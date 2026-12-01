package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class am3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vc9 b;
    public final tg3 c;
    public final xi3 d;

    public am3(xi3 xi3Var, vc9 vc9Var, tg3 tg3Var, byte b) {
        this.a = b;
        this.d = xi3Var;
        this.b = vc9Var;
        this.c = tg3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vc9 vc9Var = this.b;
        xi3 xi3Var = this.d;
        tg3 tg3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                tg3Var.setClipProgress(0.0f);
                tg3Var.setElevation(0.0f);
                xi3Var.d(vc9Var);
                xi3Var.x.remove(vc9Var);
                xi3Var.A();
                return;
            default:
                animator.removeAllListeners();
                tg3Var.setClipProgress(0.0f);
                tg3Var.setElevation(0.0f);
                xi3Var.d(vc9Var);
                xi3Var.x.remove(vc9Var);
                xi3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        xi3 xi3Var = this.d;
        switch (b) {
            case 0:
                xi3Var.y();
                return;
            default:
                xi3Var.y();
                return;
        }
    }
}
