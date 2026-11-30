package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tm4 extends AnimatorListenerAdapter {
    public final byte a;
    public final zm4 b;

    public tm4(zm4 zm4Var, byte b) {
        this.a = b;
        this.b = zm4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zm4 zm4Var = this.b;
        switch (b) {
            case 0:
                zm4Var.a.c(false, true);
                return;
            default:
                zm4Var.y = null;
                return;
        }
    }
}
