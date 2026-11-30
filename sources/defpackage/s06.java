package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s06 extends AnimatorListenerAdapter {
    public final byte a;
    public final b16 b;

    public s06(b16 b16Var, byte b) {
        this.a = b;
        this.b = b16Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b16 b16Var = this.b;
        switch (b) {
            case 0:
                b16Var.Z1.setTranslationY(0.0f);
                return;
            default:
                b16Var.c2 = false;
                b16Var.Z1.setTranslationY(0.0f);
                b16Var.j0();
                return;
        }
    }
}
