package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gn4 b;

    public cn4(gn4 gn4Var, byte b) {
        this.a = b;
        this.b = gn4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ep7.f(pdc.t0).d(new lm4(this, (byte) 4));
                return;
            default:
                ep7.f(pdc.t0).d(new lm4(this, (byte) 5));
                return;
        }
    }
}
