package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class p19 extends AnimatorListenerAdapter {
    public final byte a;
    public final q19 b;

    public p19(q19 q19Var, byte b) {
        this.a = b;
        this.b = q19Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        q19 q19Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = q19Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q19Var.s = null;
                    q19Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = q19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q19Var.s = null;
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
        q19 q19Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = q19Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q19Var.h = null;
                }
                kr7.e().k(100, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = q19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q19Var.s = null;
                    if (q19Var.x) {
                        q19Var.setLayerType(0, null);
                    }
                }
                kr7.e().k(100, 512);
                return;
            default:
                AnimatorSet animatorSet3 = q19Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q19Var.s = null;
                    gl.d3(new xi8(this, (byte) 23));
                }
                kr7.e().k(100, 512);
                return;
        }
    }
}
