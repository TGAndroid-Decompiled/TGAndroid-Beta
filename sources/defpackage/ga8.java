package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ga8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ia8 b;

    public ga8(ia8 ia8Var, byte b) {
        this.a = b;
        this.b = ia8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ia8 ia8Var = this.b;
        switch (b) {
            case 0:
                ia8Var.s = null;
                return;
            default:
                ia8Var.w = null;
                return;
        }
    }
}
