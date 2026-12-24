package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ir3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vp9 b;
    public final cm3 c;
    public final fo3 d;

    public ir3(fo3 fo3Var, vp9 vp9Var, cm3 cm3Var, byte b) {
        this.a = b;
        this.d = fo3Var;
        this.b = vp9Var;
        this.c = cm3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vp9 vp9Var = this.b;
        fo3 fo3Var = this.d;
        cm3 cm3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                cm3Var.setClipProgress(0.0f);
                cm3Var.setElevation(0.0f);
                fo3Var.d(vp9Var);
                fo3Var.x.remove(vp9Var);
                fo3Var.A();
                return;
            default:
                animator.removeAllListeners();
                cm3Var.setClipProgress(0.0f);
                cm3Var.setElevation(0.0f);
                fo3Var.d(vp9Var);
                fo3Var.x.remove(vp9Var);
                fo3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        fo3 fo3Var = this.d;
        switch (b) {
            case 0:
                fo3Var.y();
                return;
            default:
                fo3Var.y();
                return;
        }
    }
}
