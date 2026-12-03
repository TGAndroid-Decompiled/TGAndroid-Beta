package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p18 extends AnimatorListenerAdapter {
    public final byte a;
    public final b28 b;

    public p18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.V1 = 0.0f;
                b28Var.T1.setAlpha(1.0f);
                b28Var.T1.setVisibility(8);
                b28Var.T1.k();
                return;
            case 1:
                b28Var.n2.setTranslationY(0.0f);
                return;
            default:
                b28Var.q2 = false;
                b28Var.n2.setTranslationY(0.0f);
                b28Var.v0();
                return;
        }
    }
}
