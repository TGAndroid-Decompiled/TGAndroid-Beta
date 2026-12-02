package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l28 extends AnimatorListenerAdapter {
    public final byte a;
    public final m28 b;

    public l28(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.K = null;
                m28Var.f.f(new of7(this, (byte) 22));
                return;
            default:
                m28Var.f.f(new of7(this, (byte) 23));
                return;
        }
    }
}
