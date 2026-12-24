package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class ky0 extends AnimatorListenerAdapter {
    public final byte a;
    public final ry0 b;

    public ky0(ry0 ry0Var, byte b) {
        this.a = b;
        this.b = ry0Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ry0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ry0Var.y0 = null;
                    ry0Var.z0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = ry0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ry0Var.y0 = null;
                    ry0Var.z0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ry0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ry0Var.y0 = null;
                    ry0Var.z0 = (byte) 0;
                    ry0Var.i0();
                    my0 my0Var = ry0Var.x0;
                    if (my0Var != null) {
                        my0Var.a();
                    }
                    if (ry0Var.J) {
                        ry0Var.c.setLayerType(0, null);
                    }
                    if (ry0Var.V) {
                        WindowManager.LayoutParams attributes = ry0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        ry0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (ry0Var.J0) {
                    xw7.e().k(102, 512);
                }
                ry0Var.K0.e();
                return;
            default:
                AnimatorSet animatorSet2 = ry0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ry0Var.y0 = null;
                    ry0Var.z0 = (byte) 0;
                    bm.g3(new ys0(this, (byte) 8));
                }
                xw7.e().k(102, 512);
                return;
        }
    }
}
