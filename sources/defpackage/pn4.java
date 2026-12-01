package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final wn4 b;

    public pn4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                wn4Var.a.c(false, true);
                return;
            default:
                wn4Var.y = null;
                return;
        }
    }
}
