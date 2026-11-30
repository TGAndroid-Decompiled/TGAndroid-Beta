package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class c78 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final m88 c;

    public c78(m88 m88Var, boolean z, byte b) {
        this.a = b;
        this.c = m88Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        m88 m88Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    m88Var.b3.setVisibility(8);
                    m88Var.b3.k();
                    return;
                }
                return;
            default:
                pcb pcbVar = m88Var.m0;
                b6 b6Var = m88Var.i0;
                ImageView imageView = m88Var.h0;
                ImageView imageView2 = m88Var.g0;
                j88 j88Var = m88Var.Y0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                m88Var.N3 = f;
                j88Var.setTranslationY((-gl.M(8.0f)) * m88Var.N3);
                j88Var.setAlpha(1.0f - m88Var.N3);
                imageView2.setTranslationY((-gl.M(8.0f)) * m88Var.N3);
                imageView2.setAlpha(1.0f - m88Var.N3);
                imageView.setTranslationY((-gl.M(8.0f)) * m88Var.N3);
                imageView.setAlpha(1.0f - m88Var.N3);
                b6Var.setTranslationY((-gl.M(8.0f)) * m88Var.N3);
                b6Var.setAlpha((1.0f - m88Var.N3) * m88Var.O2);
                n78 n78Var = m88Var.G1;
                if (n78Var != null) {
                    n78Var.setTranslationY(gl.M(8.0f) * m88Var.N3);
                    m88Var.G1.setAlpha(1.0f - m88Var.N3);
                }
                if (pcbVar != null) {
                    pcbVar.setTranslationY((-gl.M(8.0f)) * m88Var.N3);
                    pcbVar.setAlpha(1.0f - m88Var.N3);
                }
                m88Var.u0.setAlpha(1.0f - m88Var.N3);
                i88 i88Var = m88Var.A1;
                if (i88Var != null) {
                    f2 = ((teb) i88Var).d.W;
                }
                hideInterfaceAlpha = m88Var.getHideInterfaceAlpha();
                n78 n78Var2 = m88Var.n0;
                if (n78Var2 != null) {
                    n78Var2.setAlpha((1.0f - m88Var.N3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = m88Var.x0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - m88Var.N3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                n78 n78Var3 = m88Var.z0;
                if (n78Var3 != null) {
                    n78Var3.setAlpha((1.0f - m88Var.N3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                f78 f78Var = m88Var.L1;
                if (f78Var != null) {
                    f78Var.setAlpha(1.0f - m88Var.N3);
                    m88Var.invalidate();
                }
                m88Var.M0.invalidate();
                return;
        }
    }
}
