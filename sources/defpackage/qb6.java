package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qb6 extends AnimatorListenerAdapter {
    public final byte a;
    public final zb6 b;

    public qb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                zb6Var.O1.setTranslationY(0.0f);
                return;
            default:
                zb6Var.R1 = false;
                zb6Var.O1.setTranslationY(0.0f);
                zb6Var.d0();
                return;
        }
    }
}
