package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class j98 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final ua8 c;

    public j98(ua8 ua8Var, boolean z, byte b) {
        this.a = b;
        this.c = ua8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        ua8 ua8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    ua8Var.h3.setVisibility(8);
                    ua8Var.h3.k();
                    return;
                }
                return;
            default:
                web webVar = ua8Var.s0;
                b6 b6Var = ua8Var.o0;
                ImageView imageView = ua8Var.n0;
                ImageView imageView2 = ua8Var.m0;
                ra8 ra8Var = ua8Var.e1;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ua8Var.T3 = f;
                ra8Var.setTranslationY((-gl.M(8.0f)) * ua8Var.T3);
                ra8Var.setAlpha(1.0f - ua8Var.T3);
                imageView2.setTranslationY((-gl.M(8.0f)) * ua8Var.T3);
                imageView2.setAlpha(1.0f - ua8Var.T3);
                imageView.setTranslationY((-gl.M(8.0f)) * ua8Var.T3);
                imageView.setAlpha(1.0f - ua8Var.T3);
                b6Var.setTranslationY((-gl.M(8.0f)) * ua8Var.T3);
                b6Var.setAlpha((1.0f - ua8Var.T3) * ua8Var.U2);
                u98 u98Var = ua8Var.M1;
                if (u98Var != null) {
                    u98Var.setTranslationY(gl.M(8.0f) * ua8Var.T3);
                    ua8Var.M1.setAlpha(1.0f - ua8Var.T3);
                }
                if (webVar != null) {
                    webVar.setTranslationY((-gl.M(8.0f)) * ua8Var.T3);
                    webVar.setAlpha(1.0f - ua8Var.T3);
                }
                ua8Var.A0.setAlpha(1.0f - ua8Var.T3);
                pa8 pa8Var = ua8Var.G1;
                if (pa8Var != null) {
                    f2 = ((bhb) pa8Var).d.W;
                }
                hideInterfaceAlpha = ua8Var.getHideInterfaceAlpha();
                u98 u98Var2 = ua8Var.t0;
                if (u98Var2 != null) {
                    u98Var2.setAlpha((1.0f - ua8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = ua8Var.D0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - ua8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                u98 u98Var3 = ua8Var.F0;
                if (u98Var3 != null) {
                    u98Var3.setAlpha((1.0f - ua8Var.T3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                m98 m98Var = ua8Var.R1;
                if (m98Var != null) {
                    m98Var.setAlpha(1.0f - ua8Var.T3);
                    ua8Var.invalidate();
                }
                ua8Var.S0.invalidate();
                return;
        }
    }
}
