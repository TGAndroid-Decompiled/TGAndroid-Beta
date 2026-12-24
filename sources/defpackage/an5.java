package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class an5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fn5 b;

    public an5(fn5 fn5Var, byte b) {
        this.a = b;
        this.b = fn5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fn5 fn5Var = this.b;
        switch (b) {
            case 0:
                fn5Var.b.setVisibility(8);
                fn5Var.I = false;
                fn5Var.J = 0.0f;
                return;
            default:
                fn5Var.e.setVisibility(8);
                return;
        }
    }
}
