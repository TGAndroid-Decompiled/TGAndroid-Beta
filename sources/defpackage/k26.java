package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k26 extends AnimatorListenerAdapter {
    public final byte a;
    public final t26 b;

    public k26(t26 t26Var, byte b) {
        this.a = b;
        this.b = t26Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t26 t26Var = this.b;
        switch (b) {
            case 0:
                t26Var.d2.setTranslationY(0.0f);
                return;
            default:
                t26Var.g2 = false;
                t26Var.d2.setTranslationY(0.0f);
                t26Var.l0();
                return;
        }
    }
}
