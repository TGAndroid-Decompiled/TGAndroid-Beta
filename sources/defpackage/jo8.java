package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jo8 extends AnimatorListenerAdapter {
    public final byte a;
    public final mo8 b;

    public jo8(mo8 mo8Var, byte b) {
        this.a = b;
        this.b = mo8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mo8Var.v1 = null;
                return;
            default:
                mo8Var.w1 = null;
                return;
        }
    }
}
