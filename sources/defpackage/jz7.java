package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jz7 extends AnimatorListenerAdapter {
    public final byte a;
    public final kz7 b;

    public jz7(kz7 kz7Var, byte b) {
        this.a = b;
        this.b = kz7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.K = null;
                kz7Var.f.f(new vi7(this, (byte) 18));
                return;
            default:
                kz7Var.f.f(new vi7(this, (byte) 19));
                return;
        }
    }
}
