package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tqa extends AnimatorListenerAdapter {
    public final byte a;
    public final nsa b;

    public tqa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.C0 = null;
                return;
            default:
                r7 r7Var = nsaVar.e0;
                nsaVar.Y0 = null;
                boolean z = nsaVar.b1;
                lra[] lraVarArr = nsaVar.b0;
                int i = 4;
                if (z) {
                    lraVarArr[1].setVisibility(8);
                    if (r7Var != null && !nsaVar.q()) {
                        if (nsaVar.z0()) {
                            i = 8;
                        }
                        nsaVar.setSearchItemVisibility(i);
                        nsaVar.f0 = 0.0f;
                    } else {
                        nsaVar.f0 = nsaVar.X(0.0f);
                        nsaVar.Q1(0.0f);
                    }
                    nsaVar.M1(false);
                    nsaVar.o0 = (byte) 0;
                } else {
                    lra lraVar = lraVarArr[0];
                    lraVarArr[0] = lraVarArr[1];
                    lraVarArr[1] = lraVar;
                    lraVar.setVisibility(8);
                    if (r7Var != null && nsaVar.o0 == 2) {
                        if (nsaVar.z0()) {
                            i = 8;
                        }
                        nsaVar.setSearchItemVisibility(i);
                    }
                    nsaVar.o0 = (byte) 0;
                    nsaVar.n1(1.0f, lraVarArr[0].y);
                    nsaVar.Z0();
                    nsaVar.w1();
                }
                nsaVar.Z0 = false;
                nsaVar.n1 = false;
                nsaVar.m1 = false;
                nsaVar.setHeaderEnabled(true);
                nsaVar.z0.setEnabled(true);
                return;
        }
    }
}
