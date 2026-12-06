package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ooa extends AnimatorListenerAdapter {
    public final byte a;
    public final oqa b;

    public ooa(oqa oqaVar, byte b) {
        this.a = b;
        this.b = oqaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                oqaVar.O0 = null;
                return;
            default:
                t7 t7Var = oqaVar.q0;
                oqaVar.i1 = null;
                boolean z = oqaVar.l1;
                jpa[] jpaVarArr = oqaVar.n0;
                int i = 4;
                if (z) {
                    jpaVarArr[1].setVisibility(8);
                    if (t7Var != null && !oqaVar.r()) {
                        if (oqaVar.w0()) {
                            i = 8;
                        }
                        oqaVar.setSearchItemVisibility(i);
                        oqaVar.r0 = 0.0f;
                    } else {
                        oqaVar.r0 = oqaVar.X(0.0f);
                        oqaVar.P1(0.0f);
                    }
                    oqaVar.L1(false);
                    oqaVar.A0 = (byte) 0;
                } else {
                    jpa jpaVar = jpaVarArr[0];
                    jpaVarArr[0] = jpaVarArr[1];
                    jpaVarArr[1] = jpaVar;
                    jpaVar.setVisibility(8);
                    if (t7Var != null && oqaVar.A0 == 2) {
                        if (oqaVar.w0()) {
                            i = 8;
                        }
                        oqaVar.setSearchItemVisibility(i);
                    }
                    oqaVar.A0 = (byte) 0;
                    oqaVar.k1(1.0f, jpaVarArr[0].F);
                    oqaVar.W0();
                    oqaVar.u1();
                }
                oqaVar.j1 = false;
                oqaVar.B1 = false;
                oqaVar.A1 = false;
                oqaVar.setHeaderEnabled(true);
                oqaVar.L0.setEnabled(true);
                return;
        }
    }
}
