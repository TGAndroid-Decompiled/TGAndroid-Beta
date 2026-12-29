package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class co3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ci9 b;
    public final yi3 c;
    public final bl3 d;

    public co3(bl3 bl3Var, ci9 ci9Var, yi3 yi3Var, byte b) {
        this.a = b;
        this.d = bl3Var;
        this.b = ci9Var;
        this.c = yi3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ci9 ci9Var = this.b;
        bl3 bl3Var = this.d;
        yi3 yi3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                yi3Var.setClipProgress(0.0f);
                yi3Var.setElevation(0.0f);
                bl3Var.d(ci9Var);
                bl3Var.x.remove(ci9Var);
                bl3Var.A();
                return;
            default:
                animator.removeAllListeners();
                yi3Var.setClipProgress(0.0f);
                yi3Var.setElevation(0.0f);
                bl3Var.d(ci9Var);
                bl3Var.x.remove(ci9Var);
                bl3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        bl3 bl3Var = this.d;
        switch (b) {
            case 0:
                bl3Var.y();
                return;
            default:
                bl3Var.y();
                return;
        }
    }
}
