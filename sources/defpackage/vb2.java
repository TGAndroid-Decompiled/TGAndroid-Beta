package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final wb2 b;

    public vb2(wb2 wb2Var, byte b) {
        this.a = b;
        this.b = wb2Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.U = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wb2 wb2Var = this.b;
        switch (b) {
            case 0:
                if (wb2Var.U == animator) {
                    wb2Var.getSubtitleTextView().setVisibility(4);
                    wb2Var.U = null;
                    return;
                }
                return;
            default:
                wb2Var.U = null;
                return;
        }
    }
}
