package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k12 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final t12 c;

    public k12(t12 t12Var, boolean z, byte b) {
        this.a = b;
        this.c = t12Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int L;
        byte b = this.a;
        boolean z = this.b;
        t12 t12Var = this.c;
        switch (b) {
            case 0:
                o22 o22Var = t12Var.e;
                if (!z) {
                    o22Var.B3.setVisibility(8);
                    L = 0;
                } else {
                    o22Var.u3.setVisibility(8);
                    L = hm.L(36.0f);
                }
                for (int i = 0; i < o22Var.u2.size(); i++) {
                    ((k32) o22Var.u2.valueAt(i)).setMeasureOffsetY(L);
                }
                if (t12Var.a == animator) {
                    t12Var.a = null;
                    return;
                }
                return;
            default:
                o22 o22Var2 = t12Var.e;
                o22Var2.y3 = z;
                if (!z) {
                    o22Var2.z3.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                o22 o22Var = this.c.e;
                if (this.b) {
                    o22Var.B3.setAlpha(0.0f);
                    o22Var.B3.setVisibility(0);
                    int L = hm.L(36.0f);
                    for (int i = 0; i < o22Var.u2.size(); i++) {
                        ((k32) o22Var.u2.valueAt(i)).setMeasureOffsetY(L);
                    }
                    return;
                }
                o22Var.u3.setAlpha(0.0f);
                o22Var.u3.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
