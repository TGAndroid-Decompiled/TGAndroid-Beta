package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class dy0 extends AnimatorListenerAdapter {
    public final byte a;
    public final ky0 b;

    public dy0(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = ky0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    ky0Var.i0();
                    fy0 fy0Var = ky0Var.x0;
                    if (fy0Var != null) {
                        fy0Var.a();
                    }
                    if (ky0Var.J) {
                        ky0Var.c.setLayerType(0, null);
                    }
                    if (ky0Var.V) {
                        WindowManager.LayoutParams attributes = ky0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        ky0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (ky0Var.J0) {
                    ds7.e().k(100, 512);
                }
                ky0Var.K0.e();
                return;
            default:
                AnimatorSet animatorSet2 = ky0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    ol.d3(new ss0(this, (byte) 7));
                }
                ds7.e().k(100, 512);
                return;
        }
    }
}
