package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class mb8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final wc8 c;

    public mb8(wc8 wc8Var, boolean z, byte b) {
        this.a = b;
        this.c = wc8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        wc8 wc8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    wc8Var.l3.setVisibility(8);
                    wc8Var.l3.k();
                    return;
                }
                return;
            default:
                ghb ghbVar = wc8Var.w0;
                b6 b6Var = wc8Var.s0;
                ImageView imageView = wc8Var.r0;
                ImageView imageView2 = wc8Var.q0;
                tc8 tc8Var = wc8Var.i1;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                wc8Var.X3 = f;
                tc8Var.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                tc8Var.setAlpha(1.0f - wc8Var.X3);
                imageView2.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                imageView2.setAlpha(1.0f - wc8Var.X3);
                imageView.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                imageView.setAlpha(1.0f - wc8Var.X3);
                b6Var.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                b6Var.setAlpha((1.0f - wc8Var.X3) * wc8Var.Y2);
                xb8 xb8Var = wc8Var.Q1;
                if (xb8Var != null) {
                    xb8Var.setTranslationY(pl.M(8.0f) * wc8Var.X3);
                    wc8Var.Q1.setAlpha(1.0f - wc8Var.X3);
                }
                if (ghbVar != null) {
                    ghbVar.setTranslationY((-pl.M(8.0f)) * wc8Var.X3);
                    ghbVar.setAlpha(1.0f - wc8Var.X3);
                }
                wc8Var.E0.setAlpha(1.0f - wc8Var.X3);
                sc8 sc8Var = wc8Var.K1;
                if (sc8Var != null) {
                    f2 = ((ljb) sc8Var).d.W;
                }
                hideInterfaceAlpha = wc8Var.getHideInterfaceAlpha();
                xb8 xb8Var2 = wc8Var.x0;
                if (xb8Var2 != null) {
                    xb8Var2.setAlpha((1.0f - wc8Var.X3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = wc8Var.H0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - wc8Var.X3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                xb8 xb8Var3 = wc8Var.J0;
                if (xb8Var3 != null) {
                    xb8Var3.setAlpha((1.0f - wc8Var.X3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null) {
                    pb8Var.setAlpha(1.0f - wc8Var.X3);
                    wc8Var.invalidate();
                }
                wc8Var.W0.invalidate();
                return;
        }
    }
}
