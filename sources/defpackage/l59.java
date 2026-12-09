package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class l59 extends AnimatorListenerAdapter {
    public final byte a;
    public final m59 b;

    public l59(m59 m59Var, byte b) {
        this.a = b;
        this.b = m59Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        m59 m59Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = m59Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m59Var.s = null;
                    m59Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = m59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m59Var.s = null;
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
        m59 m59Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m59Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m59Var.h = null;
                }
                dv7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = m59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m59Var.s = null;
                    if (m59Var.x) {
                        m59Var.setLayerType(0, null);
                    }
                }
                dv7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = m59Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    m59Var.s = null;
                    bm.f3(new o39(this, (byte) 2));
                }
                dv7.e().k(102, 512);
                return;
        }
    }
}
