package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final cj9 b;
    public final ii3 c;
    public final mk3 d;

    public pn3(mk3 mk3Var, cj9 cj9Var, ii3 ii3Var, byte b) {
        this.a = b;
        this.d = mk3Var;
        this.b = cj9Var;
        this.c = ii3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cj9 cj9Var = this.b;
        mk3 mk3Var = this.d;
        ii3 ii3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                ii3Var.setClipProgress(0.0f);
                ii3Var.setElevation(0.0f);
                mk3Var.d(cj9Var);
                mk3Var.x.remove(cj9Var);
                mk3Var.A();
                return;
            default:
                animator.removeAllListeners();
                ii3Var.setClipProgress(0.0f);
                ii3Var.setElevation(0.0f);
                mk3Var.d(cj9Var);
                mk3Var.x.remove(cj9Var);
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
