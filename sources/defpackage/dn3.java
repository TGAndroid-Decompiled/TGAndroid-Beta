package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ig9 b;
    public final yh3 c;
    public final ak3 d;

    public dn3(ak3 ak3Var, ig9 ig9Var, yh3 yh3Var, byte b) {
        this.a = b;
        this.d = ak3Var;
        this.b = ig9Var;
        this.c = yh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ig9 ig9Var = this.b;
        ak3 ak3Var = this.d;
        yh3 yh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                yh3Var.setClipProgress(0.0f);
                yh3Var.setElevation(0.0f);
                ak3Var.d(ig9Var);
                ak3Var.x.remove(ig9Var);
                ak3Var.A();
                return;
            default:
                animator.removeAllListeners();
                yh3Var.setClipProgress(0.0f);
                yh3Var.setElevation(0.0f);
                ak3Var.d(ig9Var);
                ak3Var.x.remove(ig9Var);
                ak3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        ak3 ak3Var = this.d;
        switch (b) {
            case 0:
                ak3Var.y();
                return;
            default:
                ak3Var.y();
                return;
        }
    }
}
