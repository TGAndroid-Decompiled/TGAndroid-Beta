package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class rx0 extends AnimatorListenerAdapter {
    public final byte a;
    public final yx0 b;

    public rx0(yx0 yx0Var, byte b) {
        this.a = b;
        this.b = yx0Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = yx0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = yx0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yx0 yx0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = yx0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
                    yx0Var.i0();
                    tx0 tx0Var = yx0Var.x0;
                    if (tx0Var != null) {
                        tx0Var.a();
                    }
                    if (yx0Var.J) {
                        yx0Var.c.setLayerType(0, null);
                    }
                    if (yx0Var.V) {
                        WindowManager.LayoutParams attributes = yx0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        yx0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (yx0Var.J0) {
                    nr7.e().k(100, 512);
                }
                yx0Var.K0.e();
                return;
            default:
                AnimatorSet animatorSet2 = yx0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    yx0Var.y0 = null;
                    yx0Var.z0 = (byte) 0;
                    gl.d3(new gs0(this, (byte) 7));
                }
                nr7.e().k(100, 512);
                return;
        }
    }
}
