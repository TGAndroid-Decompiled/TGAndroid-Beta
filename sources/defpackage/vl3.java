package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final wl3 b;

    public vl3(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = wl3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == wl3Var.e) {
                    wl3Var.e = null;
                    return;
                }
                return;
            default:
                Runnable runnable2 = wl3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == wl3Var.e) {
                    wl3Var.e = null;
                    return;
                }
                return;
        }
    }
}
