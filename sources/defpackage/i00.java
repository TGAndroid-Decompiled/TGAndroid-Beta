package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i00 extends AnimatorListenerAdapter {
    public final byte a;
    public final y42 b;

    public i00(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = y42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    y42Var.y = null;
                    y42Var.H = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = y42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    y42Var.y = null;
                    y42Var.H = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        h8b h8bVar;
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = y42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    y42Var.y = null;
                    y42Var.H = (byte) 0;
                    cn.g3(new h00(this, (byte) 1));
                }
                v28.e().k(102, 512);
                return;
            case 1:
                if (y42Var.D3 == animator) {
                    y42Var.D3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = y42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (h8bVar = y42Var.U3) != null && !h8bVar.f) {
                    hr1 hr1Var = y42Var.W3;
                    y42Var.W3 = null;
                    if (hr1Var != null) {
                        hr1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
