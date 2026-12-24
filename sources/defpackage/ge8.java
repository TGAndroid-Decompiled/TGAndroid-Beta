package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ge8 extends AnimatorListenerAdapter {
    public final byte a;
    public final he8 b;

    public ge8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.K = null;
                he8Var.f.f(new x28(this, (byte) 9));
                return;
            default:
                he8Var.f.f(new x28(this, (byte) 10));
                return;
        }
    }
}
