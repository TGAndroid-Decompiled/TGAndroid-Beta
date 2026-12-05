package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final mh3 b;

    public fh3(mh3 mh3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                mh3Var.W3 = 1.0f;
                mh3Var.Z3 = null;
                mh3Var.a4 = null;
                mh3Var.b4 = null;
                mh3Var.invalidate();
                return;
            case 1:
                mh3Var.X3 = 1.0f;
                mh3Var.invalidate();
                return;
            default:
                boolean z = mh3Var.T2;
                if (mh3Var.R2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (mh3Var.S2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = mh3Var.w4;
                if (i5 != i4) {
                    mh3Var.F(i5, i4);
                } else {
                    mh3Var.A4 = false;
                    mh3Var.y4 = i5;
                }
                mh3Var.invalidate();
                return;
        }
    }
}
