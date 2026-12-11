package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cpa extends AnimatorListenerAdapter {
    public final byte a;
    public final era b;

    public cpa(era eraVar, byte b) {
        this.a = b;
        this.b = eraVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        era eraVar = this.b;
        switch (b) {
            case 0:
                eraVar.O0 = null;
                return;
            default:
                t7 t7Var = eraVar.q0;
                eraVar.i1 = null;
                boolean z = eraVar.l1;
                ypa[] ypaVarArr = eraVar.n0;
                int i = 4;
                if (z) {
                    ypaVarArr[1].setVisibility(8);
                    if (t7Var != null && !eraVar.r()) {
                        if (eraVar.w0()) {
                            i = 8;
                        }
                        eraVar.setSearchItemVisibility(i);
                        eraVar.r0 = 0.0f;
                    } else {
                        eraVar.r0 = eraVar.X(0.0f);
                        eraVar.P1(0.0f);
                    }
                    eraVar.L1(false);
                    eraVar.A0 = (byte) 0;
                } else {
                    ypa ypaVar = ypaVarArr[0];
                    ypaVarArr[0] = ypaVarArr[1];
                    ypaVarArr[1] = ypaVar;
                    ypaVar.setVisibility(8);
                    if (t7Var != null && eraVar.A0 == 2) {
                        if (eraVar.w0()) {
                            i = 8;
                        }
                        eraVar.setSearchItemVisibility(i);
                    }
                    eraVar.A0 = (byte) 0;
                    eraVar.k1(1.0f, ypaVarArr[0].F);
                    eraVar.W0();
                    eraVar.u1();
                }
                eraVar.j1 = false;
                eraVar.B1 = false;
                eraVar.A1 = false;
                eraVar.setHeaderEnabled(true);
                eraVar.L0.setEnabled(true);
                return;
        }
    }
}
