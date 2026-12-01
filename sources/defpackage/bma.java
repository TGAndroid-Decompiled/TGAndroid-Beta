package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bma extends AnimatorListenerAdapter {
    public final byte a;
    public final coa b;

    public bma(coa coaVar, byte b) {
        this.a = b;
        this.b = coaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        coa coaVar = this.b;
        switch (b) {
            case 0:
                coaVar.O0 = null;
                return;
            default:
                r7 r7Var = coaVar.q0;
                coaVar.i1 = null;
                boolean z = coaVar.l1;
                wma[] wmaVarArr = coaVar.n0;
                int i = 4;
                if (z) {
                    wmaVarArr[1].setVisibility(8);
                    if (r7Var != null && !coaVar.q()) {
                        if (coaVar.s0()) {
                            i = 8;
                        }
                        coaVar.setSearchItemVisibility(i);
                        coaVar.r0 = 0.0f;
                    } else {
                        coaVar.r0 = coaVar.V(0.0f);
                        coaVar.K1(0.0f);
                    }
                    coaVar.G1(false);
                    coaVar.A0 = (byte) 0;
                } else {
                    wma wmaVar = wmaVarArr[0];
                    wmaVarArr[0] = wmaVarArr[1];
                    wmaVarArr[1] = wmaVar;
                    wmaVar.setVisibility(8);
                    if (r7Var != null && coaVar.A0 == 2) {
                        if (coaVar.s0()) {
                            i = 8;
                        }
                        coaVar.setSearchItemVisibility(i);
                    }
                    coaVar.A0 = (byte) 0;
                    coaVar.g1(1.0f, wmaVarArr[0].F);
                    coaVar.S0();
                    coaVar.q1();
                }
                coaVar.j1 = false;
                coaVar.B1 = false;
                coaVar.A1 = false;
                coaVar.setHeaderEnabled(true);
                coaVar.L0.setEnabled(true);
                return;
        }
    }
}
