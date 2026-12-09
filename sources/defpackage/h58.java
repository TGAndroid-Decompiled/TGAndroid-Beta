package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h58 extends AnimatorListenerAdapter {
    public final byte a;
    public final i58 b;

    public h58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.K = null;
                i58Var.f.f(new o28(this, (byte) 1));
                return;
            default:
                i58Var.f.f(new o28(this, (byte) 2));
                return;
        }
    }
}
