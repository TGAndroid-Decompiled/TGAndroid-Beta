package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v18 extends AnimatorListenerAdapter {
    public final byte a;
    public final w18 b;

    public v18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.K = null;
                w18Var.f.f(new ja7(this, (byte) 23));
                return;
            default:
                w18Var.f.f(new ja7(this, (byte) 24));
                return;
        }
    }
}
