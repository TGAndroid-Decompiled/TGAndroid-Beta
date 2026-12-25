package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ar5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final br5 c;

    public ar5(br5 br5Var, boolean z, byte b) {
        this.a = b;
        this.c = br5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ey1 ey1Var;
        ew ewVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        br5 br5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                br5Var.x = f;
                br5Var.e.setTranslationY(f * cn.M(48.0f));
                br5Var.e.setPadding(0, 0, 0, (int) (br5Var.x * cn.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                br5Var.I = f;
                br5Var.n.setScaleX(cn.V1(0.95f, 1.0f, f));
                br5Var.n.setScaleY(cn.V1(0.95f, 1.0f, br5Var.I));
                fu1 fu1Var = br5Var.f;
                if (fu1Var != null && (ey1Var = fu1Var.a) != null && (ewVar = ey1Var.e4) != null) {
                    ewVar.setScaleX(cn.V1(1.0f, 0.95f, br5Var.I));
                    br5Var.f.a.e4.setScaleY(cn.V1(1.0f, 0.95f, br5Var.I));
                }
                br5Var.h.setAlpha(br5Var.I);
                if (!z) {
                    br5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
