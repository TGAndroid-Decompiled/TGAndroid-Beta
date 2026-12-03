package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j26 extends AnimatorListenerAdapter {
    public final byte a;
    public final s26 b;

    public j26(s26 s26Var, byte b) {
        this.a = b;
        this.b = s26Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s26 s26Var = this.b;
        switch (b) {
            case 0:
                s26Var.d2.setTranslationY(0.0f);
                return;
            default:
                s26Var.g2 = false;
                s26Var.d2.setTranslationY(0.0f);
                s26Var.l0();
                return;
        }
    }
}
