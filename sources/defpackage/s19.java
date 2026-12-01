package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class s19 extends AnimatorListenerAdapter {
    public final byte a;
    public final t19 b;

    public s19(t19 t19Var, byte b) {
        this.a = b;
        this.b = t19Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        t19 t19Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = t19Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t19Var.s = null;
                    t19Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = t19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t19Var.s = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t19 t19Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t19Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t19Var.h = null;
                }
                nr7.e().k(100, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = t19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t19Var.s = null;
                    if (t19Var.x) {
                        t19Var.setLayerType(0, null);
                    }
                }
                nr7.e().k(100, 512);
                return;
            default:
                AnimatorSet animatorSet3 = t19Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    t19Var.s = null;
                    gl.d3(new dl8(this, (byte) 21));
                }
                nr7.e().k(100, 512);
                return;
        }
    }
}
