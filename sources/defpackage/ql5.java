package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ql5 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final rl5 c;

    public ql5(rl5 rl5Var, boolean z, byte b) {
        this.a = b;
        this.c = rl5Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hw1 hw1Var;
        cv cvVar;
        byte b = this.a;
        float f = 0.0f;
        boolean z = this.b;
        rl5 rl5Var = this.c;
        switch (b) {
            case 0:
                if (z) {
                    f = 1.0f;
                }
                rl5Var.x = f;
                rl5Var.e.setTranslationY(f * bm.M(48.0f));
                rl5Var.e.setPadding(0, 0, 0, (int) (rl5Var.x * bm.M(48.0f)));
                return;
            default:
                if (z) {
                    f = 1.0f;
                }
                rl5Var.F = f;
                rl5Var.n.setScaleX(bm.V1(0.95f, 1.0f, f));
                rl5Var.n.setScaleY(bm.V1(0.95f, 1.0f, rl5Var.F));
                ls1 ls1Var = rl5Var.f;
                if (ls1Var != null && (hw1Var = ls1Var.a) != null && (cvVar = hw1Var.b4) != null) {
                    cvVar.setScaleX(bm.V1(1.0f, 0.95f, rl5Var.F));
                    rl5Var.f.a.b4.setScaleY(bm.V1(1.0f, 0.95f, rl5Var.F));
                }
                rl5Var.h.setAlpha(rl5Var.F);
                if (!z) {
                    rl5Var.h.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
