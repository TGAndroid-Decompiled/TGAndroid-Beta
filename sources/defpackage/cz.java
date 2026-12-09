package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class cz extends AnimatorListenerAdapter {
    public final byte a;
    public final f32 b;

    public cz(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f32Var.y = null;
                    f32Var.E = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = f32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    f32Var.y = null;
                    f32Var.E = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fya fyaVar;
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f32Var.y = null;
                    f32Var.E = (byte) 0;
                    bm.f3(new bz(this, (byte) 0));
                }
                dv7.e().k(102, 512);
                return;
            case 1:
                if (f32Var.A3 == animator) {
                    f32Var.A3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = f32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (fyaVar = f32Var.R3) != null && !fyaVar.f) {
                    yo1 yo1Var = f32Var.T3;
                    f32Var.T3 = null;
                    if (yo1Var != null) {
                        yo1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
