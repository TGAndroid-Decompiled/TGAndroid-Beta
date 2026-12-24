package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bi3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ii3 b;

    public bi3(ii3 ii3Var, byte b) {
        this.a = b;
        this.b = ii3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        ii3 ii3Var = this.b;
        switch (b) {
            case 0:
                ii3Var.V3 = 1.0f;
                ii3Var.Y3 = null;
                ii3Var.Z3 = null;
                ii3Var.a4 = null;
                ii3Var.invalidate();
                return;
            case 1:
                ii3Var.W3 = 1.0f;
                ii3Var.invalidate();
                return;
            default:
                boolean z = ii3Var.S2;
                if (ii3Var.Q2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (ii3Var.R2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = ii3Var.v4;
                if (i5 != i4) {
                    ii3Var.F(i5, i4);
                } else {
                    ii3Var.z4 = false;
                    ii3Var.x4 = i5;
                }
                ii3Var.invalidate();
                return;
        }
    }
}
