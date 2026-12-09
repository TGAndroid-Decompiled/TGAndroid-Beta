package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jpa extends AnimatorListenerAdapter {
    public final byte a;
    public final kra b;

    public jpa(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.O0 = null;
                return;
            default:
                t7 t7Var = kraVar.q0;
                kraVar.i1 = null;
                boolean z = kraVar.l1;
                eqa[] eqaVarArr = kraVar.n0;
                int i = 4;
                if (z) {
                    eqaVarArr[1].setVisibility(8);
                    if (t7Var != null && !kraVar.s()) {
                        if (kraVar.w0()) {
                            i = 8;
                        }
                        kraVar.setSearchItemVisibility(i);
                        kraVar.r0 = 0.0f;
                    } else {
                        kraVar.r0 = kraVar.X(0.0f);
                        kraVar.P1(0.0f);
                    }
                    kraVar.L1(false);
                    kraVar.A0 = (byte) 0;
                } else {
                    eqa eqaVar = eqaVarArr[0];
                    eqaVarArr[0] = eqaVarArr[1];
                    eqaVarArr[1] = eqaVar;
                    eqaVar.setVisibility(8);
                    if (t7Var != null && kraVar.A0 == 2) {
                        if (kraVar.w0()) {
                            i = 8;
                        }
                        kraVar.setSearchItemVisibility(i);
                    }
                    kraVar.A0 = (byte) 0;
                    kraVar.k1(1.0f, eqaVarArr[0].F);
                    kraVar.W0();
                    kraVar.u1();
                }
                kraVar.j1 = false;
                kraVar.B1 = false;
                kraVar.A1 = false;
                kraVar.setHeaderEnabled(true);
                kraVar.L0.setEnabled(true);
                return;
        }
    }
}
