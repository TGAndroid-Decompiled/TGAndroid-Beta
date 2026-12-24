package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final zh8 b;

    public vh8(zh8 zh8Var, byte b) {
        this.a = b;
        this.b = zh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zh8 zh8Var = this.b;
        switch (b) {
            case 0:
                zh8Var.s1 = null;
                return;
            default:
                zh8Var.t1 = null;
                return;
        }
    }
}
