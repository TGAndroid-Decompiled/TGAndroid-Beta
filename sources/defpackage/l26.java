package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l26 extends AnimatorListenerAdapter {
    public final byte a;
    public final u26 b;

    public l26(u26 u26Var, byte b) {
        this.a = b;
        this.b = u26Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u26 u26Var = this.b;
        switch (b) {
            case 0:
                u26Var.d2.setTranslationY(0.0f);
                return;
            default:
                u26Var.g2 = false;
                u26Var.d2.setTranslationY(0.0f);
                u26Var.l0();
                return;
        }
    }
}
