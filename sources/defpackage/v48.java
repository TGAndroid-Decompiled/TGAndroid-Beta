package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v48 extends AnimatorListenerAdapter {
    public final byte a;
    public final x48 b;

    public v48(x48 x48Var, byte b) {
        this.a = b;
        this.b = x48Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.K = null;
                x48Var.f.f(new qa7(this, (byte) 29));
                return;
            default:
                x48Var.f.f(new w48(this, (byte) 0));
                return;
        }
    }
}
