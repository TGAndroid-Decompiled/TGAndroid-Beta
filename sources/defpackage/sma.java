package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sma extends AnimatorListenerAdapter {
    public final byte a;
    public final toa b;

    public sma(toa toaVar, byte b) {
        this.a = b;
        this.b = toaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        toa toaVar = this.b;
        switch (b) {
            case 0:
                toaVar.O0 = null;
                return;
            default:
                r7 r7Var = toaVar.q0;
                toaVar.i1 = null;
                boolean z = toaVar.l1;
                nna[] nnaVarArr = toaVar.n0;
                int i = 4;
                if (z) {
                    nnaVarArr[1].setVisibility(8);
                    if (r7Var != null && !toaVar.q()) {
                        if (toaVar.s0()) {
                            i = 8;
                        }
                        toaVar.setSearchItemVisibility(i);
                        toaVar.r0 = 0.0f;
                    } else {
                        toaVar.r0 = toaVar.V(0.0f);
                        toaVar.K1(0.0f);
                    }
                    toaVar.G1(false);
                    toaVar.A0 = (byte) 0;
                } else {
                    nna nnaVar = nnaVarArr[0];
                    nnaVarArr[0] = nnaVarArr[1];
                    nnaVarArr[1] = nnaVar;
                    nnaVar.setVisibility(8);
                    if (r7Var != null && toaVar.A0 == 2) {
                        if (toaVar.s0()) {
                            i = 8;
                        }
                        toaVar.setSearchItemVisibility(i);
                    }
                    toaVar.A0 = (byte) 0;
                    toaVar.g1(1.0f, nnaVarArr[0].F);
                    toaVar.S0();
                    toaVar.q1();
                }
                toaVar.j1 = false;
                toaVar.B1 = false;
                toaVar.A1 = false;
                toaVar.setHeaderEnabled(true);
                toaVar.L0.setEnabled(true);
                return;
        }
    }
}
