package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class b01 extends AnimatorListenerAdapter {
    public final byte a;
    public final i01 b;

    public b01(i01 i01Var, byte b) {
        this.a = b;
        this.b = i01Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = i01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    i01Var.i0();
                    d01 d01Var = i01Var.A0;
                    if (d01Var != null) {
                        d01Var.a();
                    }
                    if (i01Var.M) {
                        i01Var.c.setLayerType(0, null);
                    }
                    if (i01Var.Y) {
                        WindowManager.LayoutParams attributes = i01Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        i01Var.getWindow().setAttributes(attributes);
                    }
                }
                if (i01Var.M0) {
                    j38.e().k(102, 512);
                }
                i01Var.N0.e();
                return;
            default:
                AnimatorSet animatorSet2 = i01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    cn.g3(new qu0(this, (byte) 9));
                }
                j38.e().k(102, 512);
                return;
        }
    }
}
