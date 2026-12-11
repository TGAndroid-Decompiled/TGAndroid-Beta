package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class oy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final vy0 b;

    public oy0(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = vy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    vy0Var.i0();
                    qy0 qy0Var = vy0Var.x0;
                    if (qy0Var != null) {
                        qy0Var.a();
                    }
                    if (vy0Var.J) {
                        vy0Var.c.setLayerType(0, null);
                    }
                    if (vy0Var.V) {
                        WindowManager.LayoutParams attributes = vy0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        vy0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (vy0Var.J0) {
                    ru7.e().k(102, 512);
                }
                vy0Var.K0.e();
                return;
            default:
                AnimatorSet animatorSet2 = vy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    am.f3(new ct0(this, (byte) 8));
                }
                ru7.e().k(102, 512);
                return;
        }
    }
}
