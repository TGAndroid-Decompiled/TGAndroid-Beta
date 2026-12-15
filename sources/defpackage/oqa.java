package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oqa extends AnimatorListenerAdapter {
    public final byte a;
    public final qsa b;

    public oqa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                qsaVar.O0 = null;
                return;
            default:
                t7 t7Var = qsaVar.q0;
                qsaVar.i1 = null;
                boolean z = qsaVar.l1;
                kra[] kraVarArr = qsaVar.n0;
                int i = 4;
                if (z) {
                    kraVarArr[1].setVisibility(8);
                    if (t7Var != null && !qsaVar.s()) {
                        if (qsaVar.w0()) {
                            i = 8;
                        }
                        qsaVar.setSearchItemVisibility(i);
                        qsaVar.r0 = 0.0f;
                    } else {
                        qsaVar.r0 = qsaVar.X(0.0f);
                        qsaVar.P1(0.0f);
                    }
                    qsaVar.L1(false);
                    qsaVar.A0 = (byte) 0;
                } else {
                    kra kraVar = kraVarArr[0];
                    kraVarArr[0] = kraVarArr[1];
                    kraVarArr[1] = kraVar;
                    kraVar.setVisibility(8);
                    if (t7Var != null && qsaVar.A0 == 2) {
                        if (qsaVar.w0()) {
                            i = 8;
                        }
                        qsaVar.setSearchItemVisibility(i);
                    }
                    qsaVar.A0 = (byte) 0;
                    qsaVar.k1(1.0f, kraVarArr[0].F);
                    qsaVar.W0();
                    qsaVar.u1();
                }
                qsaVar.j1 = false;
                qsaVar.B1 = false;
                qsaVar.A1 = false;
                qsaVar.setHeaderEnabled(true);
                qsaVar.L0.setEnabled(true);
                return;
        }
    }
}
