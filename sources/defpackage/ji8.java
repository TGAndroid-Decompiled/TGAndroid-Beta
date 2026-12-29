package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ji8 extends AnimatorListenerAdapter {
    public final byte a;
    public final li8 b;

    public ji8(li8 li8Var, byte b) {
        this.a = b;
        this.b = li8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        li8 li8Var = this.b;
        switch (b) {
            case 0:
                li8Var.s = null;
                return;
            default:
                li8Var.w = null;
                return;
        }
    }
}
