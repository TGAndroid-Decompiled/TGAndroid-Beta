package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q16 extends AnimatorListenerAdapter {
    public final byte a;
    public final z16 b;

    public q16(z16 z16Var, byte b) {
        this.a = b;
        this.b = z16Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z16 z16Var = this.b;
        switch (b) {
            case 0:
                z16Var.Z1.setTranslationY(0.0f);
                return;
            default:
                z16Var.c2 = false;
                z16Var.Z1.setTranslationY(0.0f);
                z16Var.k0();
                return;
        }
    }
}
