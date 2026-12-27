package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class g00 extends AnimatorListenerAdapter {
    public final byte a;
    public final t42 b;

    public g00(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t42Var.y = null;
                    t42Var.H = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = t42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t42Var.y = null;
                    t42Var.H = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        z8b z8bVar;
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t42Var.y = null;
                    t42Var.H = (byte) 0;
                    an.h3(new f00(this, (byte) 1));
                }
                e38.e().k(102, 512);
                return;
            case 1:
                if (t42Var.D3 == animator) {
                    t42Var.D3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = t42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (z8bVar = t42Var.U3) != null && !z8bVar.f) {
                    dr1 dr1Var = t42Var.W3;
                    t42Var.W3 = null;
                    if (dr1Var != null) {
                        dr1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
