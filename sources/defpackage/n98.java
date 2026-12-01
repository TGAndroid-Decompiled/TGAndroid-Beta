package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class n98 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ya8 c;

    public n98(ya8 ya8Var, boolean z, byte b) {
        this.a = b;
        this.c = ya8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ya8 ya8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ya8Var.h3.setVisibility(8);
                    ya8Var.h3.k();
                    return;
                }
                return;
            default:
                afb afbVar = ya8Var.s0;
                b6 b6Var = ya8Var.o0;
                ImageView imageView = ya8Var.n0;
                ImageView imageView2 = ya8Var.m0;
                va8 va8Var = ya8Var.e1;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ya8Var.T3 = f;
                va8Var.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                va8Var.setAlpha(1.0f - ya8Var.T3);
                imageView2.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                imageView2.setAlpha(1.0f - ya8Var.T3);
                imageView.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                imageView.setAlpha(1.0f - ya8Var.T3);
                b6Var.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                b6Var.setAlpha((1.0f - ya8Var.T3) * ya8Var.U2);
                y98 y98Var = ya8Var.M1;
                if (y98Var != null) {
                    y98Var.setTranslationY(gl.M(8.0f) * ya8Var.T3);
                    ya8Var.M1.setAlpha(1.0f - ya8Var.T3);
                }
                if (afbVar != null) {
                    afbVar.setTranslationY((-gl.M(8.0f)) * ya8Var.T3);
                    afbVar.setAlpha(1.0f - ya8Var.T3);
                }
                ya8Var.A0.setAlpha(1.0f - ya8Var.T3);
                ta8 ta8Var = ya8Var.G1;
                if (ta8Var != null) {
                    f2 = ((fhb) ta8Var).d.W;
                }
                hideInterfaceAlpha = ya8Var.getHideInterfaceAlpha();
                y98 y98Var2 = ya8Var.t0;
                if (y98Var2 != null) {
                    y98Var2.setAlpha((1.0f - ya8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ya8Var.D0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ya8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                y98 y98Var3 = ya8Var.F0;
                if (y98Var3 != null) {
                    y98Var3.setAlpha((1.0f - ya8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                q98 q98Var = ya8Var.R1;
                if (q98Var != null) {
                    q98Var.setAlpha(1.0f - ya8Var.T3);
                    ya8Var.invalidate();
                }
                ya8Var.S0.invalidate();
                return;
        }
    }
}
