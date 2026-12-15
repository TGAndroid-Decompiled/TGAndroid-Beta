package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class di3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ki3 b;

    public di3(ki3 ki3Var, byte b) {
        this.a = b;
        this.b = ki3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        ki3 ki3Var = this.b;
        switch (b) {
            case 0:
                ki3Var.V3 = 1.0f;
                ki3Var.Y3 = null;
                ki3Var.Z3 = null;
                ki3Var.a4 = null;
                ki3Var.invalidate();
                return;
            case 1:
                ki3Var.W3 = 1.0f;
                ki3Var.invalidate();
                return;
            default:
                boolean z = ki3Var.S2;
                if (ki3Var.Q2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (ki3Var.R2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = ki3Var.v4;
                if (i5 != i4) {
                    ki3Var.H(i5, i4);
                } else {
                    ki3Var.z4 = false;
                    ki3Var.x4 = i5;
                }
                ki3Var.invalidate();
                return;
        }
    }
}
