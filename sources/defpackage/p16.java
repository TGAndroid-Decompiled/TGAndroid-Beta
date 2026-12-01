package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p16 extends AnimatorListenerAdapter {
    public final byte a;
    public final y16 b;

    public p16(y16 y16Var, byte b) {
        this.a = b;
        this.b = y16Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y16 y16Var = this.b;
        switch (b) {
            case 0:
                y16Var.Z1.setTranslationY(0.0f);
                return;
            default:
                y16Var.c2 = false;
                y16Var.Z1.setTranslationY(0.0f);
                y16Var.j0();
                return;
        }
    }
}
