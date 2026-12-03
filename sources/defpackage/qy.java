package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class qy extends AnimatorListenerAdapter {
    public final byte a;
    public final w22 b;

    public qy(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        mva mvaVar;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    ol.d3(new c1(this, (byte) 28));
                }
                ds7.e().k(100, 512);
                return;
            case 1:
                if (w22Var.A3 == animator) {
                    w22Var.A3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (mvaVar = w22Var.R3) != null && !mvaVar.f) {
                    po1 po1Var = w22Var.T3;
                    w22Var.T3 = null;
                    if (po1Var != null) {
                        po1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
