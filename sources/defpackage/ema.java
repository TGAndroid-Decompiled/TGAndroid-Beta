package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ema extends AnimatorListenerAdapter {
    public final byte a;
    public final foa b;

    public ema(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                foaVar.O0 = null;
                return;
            default:
                r7 r7Var = foaVar.q0;
                foaVar.i1 = null;
                boolean z = foaVar.l1;
                zma[] zmaVarArr = foaVar.n0;
                int i = 4;
                if (z) {
                    zmaVarArr[1].setVisibility(8);
                    if (r7Var != null && !foaVar.q()) {
                        if (foaVar.s0()) {
                            i = 8;
                        }
                        foaVar.setSearchItemVisibility(i);
                        foaVar.r0 = 0.0f;
                    } else {
                        foaVar.r0 = foaVar.V(0.0f);
                        foaVar.K1(0.0f);
                    }
                    foaVar.G1(false);
                    foaVar.A0 = (byte) 0;
                } else {
                    zma zmaVar = zmaVarArr[0];
                    zmaVarArr[0] = zmaVarArr[1];
                    zmaVarArr[1] = zmaVar;
                    zmaVar.setVisibility(8);
                    if (r7Var != null && foaVar.A0 == 2) {
                        if (foaVar.s0()) {
                            i = 8;
                        }
                        foaVar.setSearchItemVisibility(i);
                    }
                    foaVar.A0 = (byte) 0;
                    foaVar.g1(1.0f, zmaVarArr[0].F);
                    foaVar.S0();
                    foaVar.q1();
                }
                foaVar.j1 = false;
                foaVar.B1 = false;
                foaVar.A1 = false;
                foaVar.setHeaderEnabled(true);
                foaVar.L0.setEnabled(true);
                return;
        }
    }
}
