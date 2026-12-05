package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class coa extends AnimatorListenerAdapter {
    public final byte a;
    public final bqa b;

    public coa(bqa bqaVar, byte b) {
        this.a = b;
        this.b = bqaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bqa bqaVar = this.b;
        switch (b) {
            case 0:
                bqaVar.O0 = null;
                return;
            default:
                s7 s7Var = bqaVar.q0;
                bqaVar.i1 = null;
                boolean z = bqaVar.l1;
                xoa[] xoaVarArr = bqaVar.n0;
                int i = 4;
                if (z) {
                    xoaVarArr[1].setVisibility(8);
                    if (s7Var != null && !bqaVar.s()) {
                        if (bqaVar.w0()) {
                            i = 8;
                        }
                        bqaVar.setSearchItemVisibility(i);
                        bqaVar.r0 = 0.0f;
                    } else {
                        bqaVar.r0 = bqaVar.X(0.0f);
                        bqaVar.P1(0.0f);
                    }
                    bqaVar.L1(false);
                    bqaVar.A0 = (byte) 0;
                } else {
                    xoa xoaVar = xoaVarArr[0];
                    xoaVarArr[0] = xoaVarArr[1];
                    xoaVarArr[1] = xoaVar;
                    xoaVar.setVisibility(8);
                    if (s7Var != null && bqaVar.A0 == 2) {
                        if (bqaVar.w0()) {
                            i = 8;
                        }
                        bqaVar.setSearchItemVisibility(i);
                    }
                    bqaVar.A0 = (byte) 0;
                    bqaVar.k1(1.0f, xoaVarArr[0].F);
                    bqaVar.W0();
                    bqaVar.u1();
                }
                bqaVar.j1 = false;
                bqaVar.B1 = false;
                bqaVar.A1 = false;
                bqaVar.setHeaderEnabled(true);
                bqaVar.L0.setEnabled(true);
                return;
        }
    }
}
