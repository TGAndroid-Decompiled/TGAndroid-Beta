package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final sh3 b;

    public lh3(sh3 sh3Var, byte b) {
        this.a = b;
        this.b = sh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        sh3 sh3Var = this.b;
        switch (b) {
            case 0:
                sh3Var.V3 = 1.0f;
                sh3Var.Y3 = null;
                sh3Var.Z3 = null;
                sh3Var.a4 = null;
                sh3Var.invalidate();
                return;
            case 1:
                sh3Var.W3 = 1.0f;
                sh3Var.invalidate();
                return;
            default:
                boolean z = sh3Var.S2;
                if (sh3Var.Q2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (sh3Var.R2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = sh3Var.v4;
                if (i5 != i4) {
                    sh3Var.H(i5, i4);
                } else {
                    sh3Var.z4 = false;
                    sh3Var.x4 = i5;
                }
                sh3Var.invalidate();
                return;
        }
    }
}
