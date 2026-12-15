package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pqa extends AnimatorListenerAdapter {
    public final byte a;
    public final rsa b;

    public pqa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                rsaVar.O0 = null;
                return;
            default:
                t7 t7Var = rsaVar.q0;
                rsaVar.i1 = null;
                boolean z = rsaVar.l1;
                lra[] lraVarArr = rsaVar.n0;
                int i = 4;
                if (z) {
                    lraVarArr[1].setVisibility(8);
                    if (t7Var != null && !rsaVar.s()) {
                        if (rsaVar.w0()) {
                            i = 8;
                        }
                        rsaVar.setSearchItemVisibility(i);
                        rsaVar.r0 = 0.0f;
                    } else {
                        rsaVar.r0 = rsaVar.X(0.0f);
                        rsaVar.P1(0.0f);
                    }
                    rsaVar.L1(false);
                    rsaVar.A0 = (byte) 0;
                } else {
                    lra lraVar = lraVarArr[0];
                    lraVarArr[0] = lraVarArr[1];
                    lraVarArr[1] = lraVar;
                    lraVar.setVisibility(8);
                    if (t7Var != null && rsaVar.A0 == 2) {
                        if (rsaVar.w0()) {
                            i = 8;
                        }
                        rsaVar.setSearchItemVisibility(i);
                    }
                    rsaVar.A0 = (byte) 0;
                    rsaVar.k1(1.0f, lraVarArr[0].F);
                    rsaVar.W0();
                    rsaVar.u1();
                }
                rsaVar.j1 = false;
                rsaVar.B1 = false;
                rsaVar.A1 = false;
                rsaVar.setHeaderEnabled(true);
                rsaVar.L0.setEnabled(true);
                return;
        }
    }
}
