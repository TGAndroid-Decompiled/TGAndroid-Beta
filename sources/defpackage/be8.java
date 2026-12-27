package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class be8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ce8 b;

    public be8(ce8 ce8Var, byte b) {
        this.a = b;
        this.b = ce8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.K = null;
                ce8Var.f.f(new s28(this, (byte) 9));
                return;
            default:
                ce8Var.f.f(new s28(this, (byte) 10));
                return;
        }
    }
}
