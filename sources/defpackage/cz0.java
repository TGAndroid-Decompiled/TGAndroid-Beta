package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
public final class cz0 extends AnimatorListenerAdapter {
    public final byte a;
    public final jz0 b;

    public cz0(jz0 jz0Var, byte b) {
        this.a = b;
        this.b = jz0Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = jz0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    jz0Var.h0();
                    ez0 ez0Var = jz0Var.A0;
                    if (ez0Var != null) {
                        ez0Var.a();
                    }
                    if (jz0Var.M) {
                        jz0Var.c.setLayerType(0, null);
                    }
                    if (jz0Var.Y) {
                        WindowManager.LayoutParams attributes = jz0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        jz0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (jz0Var.M0) {
                    v18.e().k(102, 512);
                }
                jz0Var.N0.e();
                return;
            default:
                AnimatorSet animatorSet2 = jz0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    cm.f3(new rt0(this, (byte) 7));
                }
                v18.e().k(102, 512);
                return;
        }
    }
}
