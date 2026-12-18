package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class gz extends AnimatorListenerAdapter {
    public final byte a;
    public final d42 b;

    public gz(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d42Var.y = null;
                    d42Var.H = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = d42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d42Var.y = null;
                    d42Var.H = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        j7b j7bVar;
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d42Var.y = null;
                    d42Var.H = (byte) 0;
                    cm.f3(new b1(this, (byte) 29));
                }
                v18.e().k(102, 512);
                return;
            case 1:
                if (d42Var.D3 == animator) {
                    d42Var.D3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = d42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (j7bVar = d42Var.U3) != null && !j7bVar.f) {
                    hq1 hq1Var = d42Var.W3;
                    d42Var.W3 = null;
                    if (hq1Var != null) {
                        hq1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
