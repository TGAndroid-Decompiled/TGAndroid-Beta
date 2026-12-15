package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i58 extends AnimatorListenerAdapter {
    public final byte a;
    public final u58 b;

    public i58(u58 u58Var, byte b) {
        this.a = b;
        this.b = u58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                u58Var.C1 = 0.0f;
                u58Var.A1.setAlpha(1.0f);
                u58Var.A1.setVisibility(8);
                u58Var.A1.k();
                return;
            case 1:
                u58Var.U1.setTranslationY(0.0f);
                return;
            default:
                u58Var.X1 = false;
                u58Var.U1.setTranslationY(0.0f);
                u58Var.n0();
                return;
        }
    }
}
