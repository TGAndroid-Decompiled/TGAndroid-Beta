package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k28 extends AnimatorListenerAdapter {
    public final byte a;
    public final l28 b;

    public k28(l28 l28Var, byte b) {
        this.a = b;
        this.b = l28Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                l28Var.K = null;
                l28Var.f.f(new nf7(this, (byte) 22));
                return;
            default:
                l28Var.f.f(new nf7(this, (byte) 23));
                return;
        }
    }
}
