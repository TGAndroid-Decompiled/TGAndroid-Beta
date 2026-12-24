package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ec2 b;

    public dc2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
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
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                if (ec2Var.U == animator) {
                    ec2Var.getSubtitleTextView().setVisibility(4);
                    ec2Var.U = null;
                    return;
                }
                return;
            default:
                ec2Var.U = null;
                return;
        }
    }
}
