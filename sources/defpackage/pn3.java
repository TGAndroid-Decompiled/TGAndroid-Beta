package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final bh9 b;
    public final ji3 c;
    public final mk3 d;

    public pn3(mk3 mk3Var, bh9 bh9Var, ji3 ji3Var, byte b) {
        this.a = b;
        this.d = mk3Var;
        this.b = bh9Var;
        this.c = ji3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bh9 bh9Var = this.b;
        mk3 mk3Var = this.d;
        ji3 ji3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ji3Var.setClipProgress(0.0f);
                ji3Var.setElevation(0.0f);
                mk3Var.d(bh9Var);
                mk3Var.x.remove(bh9Var);
                mk3Var.A();
                return;
            default:
                animator.removeAllListeners();
                ji3Var.setClipProgress(0.0f);
                ji3Var.setElevation(0.0f);
                mk3Var.d(bh9Var);
                mk3Var.x.remove(bh9Var);
                mk3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        mk3 mk3Var = this.d;
        switch (b) {
            case 0:
                mk3Var.y();
                return;
            default:
                mk3Var.y();
                return;
        }
    }
}
