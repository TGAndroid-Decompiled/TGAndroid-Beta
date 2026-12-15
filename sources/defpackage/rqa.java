package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rqa extends AnimatorListenerAdapter {
    public final byte a;
    public final tsa b;

    public rqa(tsa tsaVar, byte b) {
        this.a = b;
        this.b = tsaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                tsaVar.O0 = null;
                return;
            default:
                t7 t7Var = tsaVar.q0;
                tsaVar.i1 = null;
                boolean z = tsaVar.l1;
                nra[] nraVarArr = tsaVar.n0;
                int i = 4;
                if (z) {
                    nraVarArr[1].setVisibility(8);
                    if (t7Var != null && !tsaVar.s()) {
                        if (tsaVar.w0()) {
                            i = 8;
                        }
                        tsaVar.setSearchItemVisibility(i);
                        tsaVar.r0 = 0.0f;
                    } else {
                        tsaVar.r0 = tsaVar.X(0.0f);
                        tsaVar.P1(0.0f);
                    }
                    tsaVar.L1(false);
                    tsaVar.A0 = (byte) 0;
                } else {
                    nra nraVar = nraVarArr[0];
                    nraVarArr[0] = nraVarArr[1];
                    nraVarArr[1] = nraVar;
                    nraVar.setVisibility(8);
                    if (t7Var != null && tsaVar.A0 == 2) {
                        if (tsaVar.w0()) {
                            i = 8;
                        }
                        tsaVar.setSearchItemVisibility(i);
                    }
                    tsaVar.A0 = (byte) 0;
                    tsaVar.k1(1.0f, nraVarArr[0].F);
                    tsaVar.W0();
                    tsaVar.u1();
                }
                tsaVar.j1 = false;
                tsaVar.B1 = false;
                tsaVar.A1 = false;
                tsaVar.setHeaderEnabled(true);
                tsaVar.L0.setEnabled(true);
                return;
        }
    }
}
