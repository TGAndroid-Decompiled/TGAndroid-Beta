package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u78 extends AnimatorListenerAdapter {
    public final byte a;
    public final v78 b;

    public u78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.K = null;
                v78Var.f.f(new a58(this, (byte) 1));
                return;
            default:
                v78Var.f.f(new a58(this, (byte) 2));
                return;
        }
    }
}
