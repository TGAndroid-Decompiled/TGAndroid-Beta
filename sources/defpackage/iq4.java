package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class iq4 extends AnimatorListenerAdapter {
    public final byte a;
    public final oq4 b;

    public iq4(oq4 oq4Var, byte b) {
        this.a = b;
        this.b = oq4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oq4 oq4Var = this.b;
        switch (b) {
            case 0:
                oq4Var.a.c(false, true);
                return;
            default:
                oq4Var.z = null;
                return;
        }
    }
}
