package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tma extends AnimatorListenerAdapter {
    public final byte a;
    public final uoa b;

    public tma(uoa uoaVar, byte b) {
        this.a = b;
        this.b = uoaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                uoaVar.O0 = null;
                return;
            default:
                r7 r7Var = uoaVar.q0;
                uoaVar.i1 = null;
                boolean z = uoaVar.l1;
                ona[] onaVarArr = uoaVar.n0;
                int i = 4;
                if (z) {
                    onaVarArr[1].setVisibility(8);
                    if (r7Var != null && !uoaVar.q()) {
                        if (uoaVar.s0()) {
                            i = 8;
                        }
                        uoaVar.setSearchItemVisibility(i);
                        uoaVar.r0 = 0.0f;
                    } else {
                        uoaVar.r0 = uoaVar.V(0.0f);
                        uoaVar.K1(0.0f);
                    }
                    uoaVar.G1(false);
                    uoaVar.A0 = (byte) 0;
                } else {
                    ona onaVar = onaVarArr[0];
                    onaVarArr[0] = onaVarArr[1];
                    onaVarArr[1] = onaVar;
                    onaVar.setVisibility(8);
                    if (r7Var != null && uoaVar.A0 == 2) {
                        if (uoaVar.s0()) {
                            i = 8;
                        }
                        uoaVar.setSearchItemVisibility(i);
                    }
                    uoaVar.A0 = (byte) 0;
                    uoaVar.g1(1.0f, onaVarArr[0].F);
                    uoaVar.S0();
                    uoaVar.q1();
                }
                uoaVar.j1 = false;
                uoaVar.B1 = false;
                uoaVar.A1 = false;
                uoaVar.setHeaderEnabled(true);
                uoaVar.L0.setEnabled(true);
                return;
        }
    }
}
