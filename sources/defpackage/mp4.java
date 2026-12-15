package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mp4 extends AnimatorListenerAdapter {
    public final byte a;
    public final rp4 b;

    public mp4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                rp4Var.a.c(false, true);
                return;
            default:
                rp4Var.y = null;
                return;
        }
    }
}
