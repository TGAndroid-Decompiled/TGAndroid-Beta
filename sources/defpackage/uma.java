package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uma extends AnimatorListenerAdapter {
    public final byte a;
    public final uoa b;

    public uma(uoa uoaVar, byte b) {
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
                pna[] pnaVarArr = uoaVar.n0;
                int i = 4;
                if (z) {
                    pnaVarArr[1].setVisibility(8);
                    if (r7Var != null && !uoaVar.s()) {
                        if (uoaVar.w0()) {
                            i = 8;
                        }
                        uoaVar.setSearchItemVisibility(i);
                        uoaVar.r0 = 0.0f;
                    } else {
                        uoaVar.r0 = uoaVar.X(0.0f);
                        uoaVar.P1(0.0f);
                    }
                    uoaVar.L1(false);
                    uoaVar.A0 = (byte) 0;
                } else {
                    pna pnaVar = pnaVarArr[0];
                    pnaVarArr[0] = pnaVarArr[1];
                    pnaVarArr[1] = pnaVar;
                    pnaVar.setVisibility(8);
                    if (r7Var != null && uoaVar.A0 == 2) {
                        if (uoaVar.w0()) {
                            i = 8;
                        }
                        uoaVar.setSearchItemVisibility(i);
                    }
                    uoaVar.A0 = (byte) 0;
                    uoaVar.k1(1.0f, pnaVarArr[0].F);
                    uoaVar.W0();
                    uoaVar.u1();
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
