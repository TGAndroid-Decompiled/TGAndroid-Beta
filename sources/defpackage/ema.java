package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ema extends AnimatorListenerAdapter {
    public final byte a;
    public final eoa b;

    public ema(eoa eoaVar, byte b) {
        this.a = b;
        this.b = eoaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                eoaVar.O0 = null;
                return;
            default:
                r7 r7Var = eoaVar.q0;
                eoaVar.i1 = null;
                boolean z = eoaVar.l1;
                zma[] zmaVarArr = eoaVar.n0;
                int i = 4;
                if (z) {
                    zmaVarArr[1].setVisibility(8);
                    if (r7Var != null && !eoaVar.q()) {
                        if (eoaVar.s0()) {
                            i = 8;
                        }
                        eoaVar.setSearchItemVisibility(i);
                        eoaVar.r0 = 0.0f;
                    } else {
                        eoaVar.r0 = eoaVar.V(0.0f);
                        eoaVar.K1(0.0f);
                    }
                    eoaVar.G1(false);
                    eoaVar.A0 = (byte) 0;
                } else {
                    zma zmaVar = zmaVarArr[0];
                    zmaVarArr[0] = zmaVarArr[1];
                    zmaVarArr[1] = zmaVar;
                    zmaVar.setVisibility(8);
                    if (r7Var != null && eoaVar.A0 == 2) {
                        if (eoaVar.s0()) {
                            i = 8;
                        }
                        eoaVar.setSearchItemVisibility(i);
                    }
                    eoaVar.A0 = (byte) 0;
                    eoaVar.g1(1.0f, zmaVarArr[0].F);
                    eoaVar.S0();
                    eoaVar.q1();
                }
                eoaVar.j1 = false;
                eoaVar.B1 = false;
                eoaVar.A1 = false;
                eoaVar.setHeaderEnabled(true);
                eoaVar.L0.setEnabled(true);
                return;
        }
    }
}
