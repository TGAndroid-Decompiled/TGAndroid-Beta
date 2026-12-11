package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cn3 extends AnimatorListenerAdapter {
    public final byte a;
    public final zf9 b;
    public final xh3 c;
    public final zj3 d;

    public cn3(zj3 zj3Var, zf9 zf9Var, xh3 xh3Var, byte b) {
        this.a = b;
        this.d = zj3Var;
        this.b = zf9Var;
        this.c = xh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zf9 zf9Var = this.b;
        zj3 zj3Var = this.d;
        xh3 xh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                xh3Var.setClipProgress(0.0f);
                xh3Var.setElevation(0.0f);
                zj3Var.d(zf9Var);
                zj3Var.x.remove(zf9Var);
                zj3Var.A();
                return;
            default:
                animator.removeAllListeners();
                xh3Var.setClipProgress(0.0f);
                xh3Var.setElevation(0.0f);
                zj3Var.d(zf9Var);
                zj3Var.x.remove(zf9Var);
                zj3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        zj3 zj3Var = this.d;
        switch (b) {
            case 0:
                zj3Var.y();
                return;
            default:
                zj3Var.y();
                return;
        }
    }
}
