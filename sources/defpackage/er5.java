package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class er5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final fr5 c;

    public er5(fr5 fr5Var, boolean z, byte b) {
        this.a = b;
        this.c = fr5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        gy1 gy1Var;
        ew ewVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        fr5 fr5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                fr5Var.x = f;
                fr5Var.e.setTranslationY(f * cn.M(48.0f));
                fr5Var.e.setPadding(0, 0, 0, (int) (fr5Var.x * cn.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                fr5Var.I = f;
                fr5Var.n.setScaleX(cn.V1(0.95f, 1.0f, f));
                fr5Var.n.setScaleY(cn.V1(0.95f, 1.0f, fr5Var.I));
                hu1 hu1Var = fr5Var.f;
                if (hu1Var != null && (gy1Var = hu1Var.a) != null && (ewVar = gy1Var.e4) != null) {
                    ewVar.setScaleX(cn.V1(1.0f, 0.95f, fr5Var.I));
                    fr5Var.f.a.e4.setScaleY(cn.V1(1.0f, 0.95f, fr5Var.I));
                }
                fr5Var.h.setAlpha(fr5Var.I);
                if (!z) {
                    fr5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
