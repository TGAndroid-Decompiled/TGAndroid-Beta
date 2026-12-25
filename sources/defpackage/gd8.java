package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final hd8 b;

    public gd8(hd8 hd8Var, byte b) {
        this.a = b;
        this.b = hd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.K = null;
                hd8Var.f.f(new p18(this, (byte) 11));
                return;
            default:
                hd8Var.f.f(new p18(this, (byte) 12));
                return;
        }
    }
}
