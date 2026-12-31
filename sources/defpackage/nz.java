package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class nz extends AnimatorListenerAdapter {
    public final byte a;
    public final s12 b;

    public nz(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s12Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s12Var.y = null;
                    s12Var.H = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = s12Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s12Var.y = null;
                    s12Var.H = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ata ataVar;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s12Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s12Var.y = null;
                    s12Var.H = (byte) 0;
                    pm.h3(new mz(this, (byte) 1));
                }
                ws7.e().k(102, 512);
                return;
            case 1:
                if (s12Var.D3 == animator) {
                    s12Var.D3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = s12Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (ataVar = s12Var.U3) != null && !ataVar.f) {
                    qo1 qo1Var = s12Var.W3;
                    s12Var.W3 = null;
                    if (qo1Var != null) {
                        qo1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
