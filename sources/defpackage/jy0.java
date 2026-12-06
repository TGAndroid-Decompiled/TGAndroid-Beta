package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class jy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final qy0 b;

    public jy0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = qy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    qy0Var.i0();
                    ly0 ly0Var = qy0Var.x0;
                    if (ly0Var != null) {
                        ly0Var.a();
                    }
                    if (qy0Var.J) {
                        qy0Var.c.setLayerType(0, null);
                    }
                    if (qy0Var.V) {
                        WindowManager.LayoutParams attributes = qy0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        qy0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (qy0Var.J0) {
                    yt7.e().k(102, 512);
                }
                qy0Var.K0.e();
                return;
            default:
                AnimatorSet animatorSet2 = qy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    ul.e3(new ys0(this, (byte) 7));
                }
                yt7.e().k(102, 512);
                return;
        }
    }
}
