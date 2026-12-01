package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class m98 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xa8 c;

    public m98(xa8 xa8Var, boolean z, byte b) {
        this.a = b;
        this.c = xa8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        xa8 xa8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    xa8Var.h3.setVisibility(8);
                    xa8Var.h3.k();
                    return;
                }
                return;
            default:
                zeb zebVar = xa8Var.s0;
                b6 b6Var = xa8Var.o0;
                ImageView imageView = xa8Var.n0;
                ImageView imageView2 = xa8Var.m0;
                ua8 ua8Var = xa8Var.e1;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xa8Var.T3 = f;
                ua8Var.setTranslationY((-gl.M(8.0f)) * xa8Var.T3);
                ua8Var.setAlpha(1.0f - xa8Var.T3);
                imageView2.setTranslationY((-gl.M(8.0f)) * xa8Var.T3);
                imageView2.setAlpha(1.0f - xa8Var.T3);
                imageView.setTranslationY((-gl.M(8.0f)) * xa8Var.T3);
                imageView.setAlpha(1.0f - xa8Var.T3);
                b6Var.setTranslationY((-gl.M(8.0f)) * xa8Var.T3);
                b6Var.setAlpha((1.0f - xa8Var.T3) * xa8Var.U2);
                x98 x98Var = xa8Var.M1;
                if (x98Var != null) {
                    x98Var.setTranslationY(gl.M(8.0f) * xa8Var.T3);
                    xa8Var.M1.setAlpha(1.0f - xa8Var.T3);
                }
                if (zebVar != null) {
                    zebVar.setTranslationY((-gl.M(8.0f)) * xa8Var.T3);
                    zebVar.setAlpha(1.0f - xa8Var.T3);
                }
                xa8Var.A0.setAlpha(1.0f - xa8Var.T3);
                sa8 sa8Var = xa8Var.G1;
                if (sa8Var != null) {
                    f2 = ((ehb) sa8Var).d.W;
                }
                hideInterfaceAlpha = xa8Var.getHideInterfaceAlpha();
                x98 x98Var2 = xa8Var.t0;
                if (x98Var2 != null) {
                    x98Var2.setAlpha((1.0f - xa8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = xa8Var.D0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - xa8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                x98 x98Var3 = xa8Var.F0;
                if (x98Var3 != null) {
                    x98Var3.setAlpha((1.0f - xa8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                p98 p98Var = xa8Var.R1;
                if (p98Var != null) {
                    p98Var.setAlpha(1.0f - xa8Var.T3);
                    xa8Var.invalidate();
                }
                xa8Var.S0.invalidate();
                return;
        }
    }
}
