package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ua6 extends AnimatorListenerAdapter {
    public final byte a;
    public final va6 b;
    public final wa6 c;

    public ua6(wa6 wa6Var, va6 va6Var, byte b) {
        this.a = b;
        this.c = wa6Var;
        this.b = va6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wa6 wa6Var = this.c;
        va6 va6Var = this.b;
        switch (b) {
            case 0:
                va6Var.f = null;
                wa6Var.a();
                return;
            default:
                va6Var.f = null;
                wa6Var.a();
                return;
        }
    }
}
