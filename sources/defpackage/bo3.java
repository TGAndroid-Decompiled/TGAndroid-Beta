package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bo3 extends AnimatorListenerAdapter {
    public final byte a;
    public final kg9 b;
    public final xi3 c;
    public final al3 d;

    public bo3(al3 al3Var, kg9 kg9Var, xi3 xi3Var, byte b) {
        this.a = b;
        this.d = al3Var;
        this.b = kg9Var;
        this.c = xi3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kg9 kg9Var = this.b;
        al3 al3Var = this.d;
        xi3 xi3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                xi3Var.setClipProgress(0.0f);
                xi3Var.setElevation(0.0f);
                al3Var.d(kg9Var);
                al3Var.x.remove(kg9Var);
                al3Var.A();
                return;
            default:
                animator.removeAllListeners();
                xi3Var.setClipProgress(0.0f);
                xi3Var.setElevation(0.0f);
                al3Var.d(kg9Var);
                al3Var.x.remove(kg9Var);
                al3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        al3 al3Var = this.d;
        switch (b) {
            case 0:
                al3Var.y();
                return;
            default:
                al3Var.y();
                return;
        }
    }
}
