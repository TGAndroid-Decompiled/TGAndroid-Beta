package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e46 extends AnimatorListenerAdapter {
    public final byte a;
    public final o46 b;

    public e46(o46 o46Var, byte b) {
        this.a = b;
        this.b = o46Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o46 o46Var = this.b;
        switch (b) {
            case 0:
                o46Var.J1.setTranslationY(0.0f);
                return;
            default:
                o46Var.M1 = false;
                o46Var.J1.setTranslationY(0.0f);
                o46Var.d0();
                return;
        }
    }
}
