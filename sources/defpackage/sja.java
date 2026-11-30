package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sja extends AnimatorListenerAdapter {
    public final byte a;
    public final sla b;

    public sja(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sla slaVar = this.b;
        switch (b) {
            case 0:
                slaVar.O0 = null;
                return;
            default:
                r7 r7Var = slaVar.q0;
                slaVar.i1 = null;
                boolean z = slaVar.l1;
                nka[] nkaVarArr = slaVar.n0;
                int i = 4;
                if (z) {
                    nkaVarArr[1].setVisibility(8);
                    if (r7Var != null && !slaVar.q()) {
                        if (slaVar.s0()) {
                            i = 8;
                        }
                        slaVar.setSearchItemVisibility(i);
                        slaVar.r0 = 0.0f;
                    } else {
                        slaVar.r0 = slaVar.V(0.0f);
                        slaVar.K1(0.0f);
                    }
                    slaVar.G1(false);
                    slaVar.A0 = (byte) 0;
                } else {
                    nka nkaVar = nkaVarArr[0];
                    nkaVarArr[0] = nkaVarArr[1];
                    nkaVarArr[1] = nkaVar;
                    nkaVar.setVisibility(8);
                    if (r7Var != null && slaVar.A0 == 2) {
                        if (slaVar.s0()) {
                            i = 8;
                        }
                        slaVar.setSearchItemVisibility(i);
                    }
                    slaVar.A0 = (byte) 0;
                    slaVar.g1(1.0f, nkaVarArr[0].F);
                    slaVar.S0();
                    slaVar.q1();
                }
                slaVar.j1 = false;
                slaVar.B1 = false;
                slaVar.A1 = false;
                slaVar.setHeaderEnabled(true);
                slaVar.L0.setEnabled(true);
                return;
        }
    }
}
