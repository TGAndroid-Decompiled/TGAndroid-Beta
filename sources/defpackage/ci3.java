package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ci3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ji3 b;

    public ci3(ji3 ji3Var, byte b) {
        this.a = b;
        this.b = ji3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        ji3 ji3Var = this.b;
        switch (b) {
            case 0:
                ji3Var.V3 = 1.0f;
                ji3Var.Y3 = null;
                ji3Var.Z3 = null;
                ji3Var.a4 = null;
                ji3Var.invalidate();
                return;
            case 1:
                ji3Var.W3 = 1.0f;
                ji3Var.invalidate();
                return;
            default:
                boolean z = ji3Var.S2;
                if (ji3Var.Q2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (ji3Var.R2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = ji3Var.v4;
                if (i5 != i4) {
                    ji3Var.H(i5, i4);
                } else {
                    ji3Var.z4 = false;
                    ji3Var.x4 = i5;
                }
                ji3Var.invalidate();
                return;
        }
    }
}
