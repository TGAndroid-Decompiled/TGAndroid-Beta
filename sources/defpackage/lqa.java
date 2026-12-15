package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lqa extends AnimatorListenerAdapter {
    public final byte a;
    public final nsa b;

    public lqa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.O0 = null;
                return;
            default:
                t7 t7Var = nsaVar.q0;
                nsaVar.i1 = null;
                boolean z = nsaVar.l1;
                gra[] graVarArr = nsaVar.n0;
                int i = 4;
                if (z) {
                    graVarArr[1].setVisibility(8);
                    if (t7Var != null && !nsaVar.s()) {
                        if (nsaVar.w0()) {
                            i = 8;
                        }
                        nsaVar.setSearchItemVisibility(i);
                        nsaVar.r0 = 0.0f;
                    } else {
                        nsaVar.r0 = nsaVar.X(0.0f);
                        nsaVar.P1(0.0f);
                    }
                    nsaVar.L1(false);
                    nsaVar.A0 = (byte) 0;
                } else {
                    gra graVar = graVarArr[0];
                    graVarArr[0] = graVarArr[1];
                    graVarArr[1] = graVar;
                    graVar.setVisibility(8);
                    if (t7Var != null && nsaVar.A0 == 2) {
                        if (nsaVar.w0()) {
                            i = 8;
                        }
                        nsaVar.setSearchItemVisibility(i);
                    }
                    nsaVar.A0 = (byte) 0;
                    nsaVar.k1(1.0f, graVarArr[0].F);
                    nsaVar.W0();
                    nsaVar.u1();
                }
                nsaVar.j1 = false;
                nsaVar.B1 = false;
                nsaVar.A1 = false;
                nsaVar.setHeaderEnabled(true);
                nsaVar.L0.setEnabled(true);
                return;
        }
    }
}
