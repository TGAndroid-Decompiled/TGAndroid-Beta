package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c46 extends AnimatorListenerAdapter {
    public final byte a;
    public final l46 b;

    public c46(l46 l46Var, byte b) {
        this.a = b;
        this.b = l46Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l46 l46Var = this.b;
        switch (b) {
            case 0:
                l46Var.J1.setTranslationY(0.0f);
                return;
            default:
                l46Var.M1 = false;
                l46Var.J1.setTranslationY(0.0f);
                l46Var.d0();
                return;
        }
    }
}
