package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class apa extends AnimatorListenerAdapter {
    public final byte a;
    public final uqa b;

    public apa(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.C0 = null;
                return;
            default:
                r7 r7Var = uqaVar.e0;
                uqaVar.Y0 = null;
                boolean z = uqaVar.b1;
                spa[] spaVarArr = uqaVar.b0;
                int i = 4;
                if (z) {
                    spaVarArr[1].setVisibility(8);
                    if (r7Var != null && !uqaVar.q()) {
                        if (uqaVar.z0()) {
                            i = 8;
                        }
                        uqaVar.setSearchItemVisibility(i);
                        uqaVar.f0 = 0.0f;
                    } else {
                        uqaVar.f0 = uqaVar.X(0.0f);
                        uqaVar.Q1(0.0f);
                    }
                    uqaVar.M1(false);
                    uqaVar.o0 = (byte) 0;
                } else {
                    spa spaVar = spaVarArr[0];
                    spaVarArr[0] = spaVarArr[1];
                    spaVarArr[1] = spaVar;
                    spaVar.setVisibility(8);
                    if (r7Var != null && uqaVar.o0 == 2) {
                        if (uqaVar.z0()) {
                            i = 8;
                        }
                        uqaVar.setSearchItemVisibility(i);
                    }
                    uqaVar.o0 = (byte) 0;
                    uqaVar.n1(1.0f, spaVarArr[0].y);
                    uqaVar.Z0();
                    uqaVar.w1();
                }
                uqaVar.Z0 = false;
                uqaVar.n1 = false;
                uqaVar.m1 = false;
                uqaVar.setHeaderEnabled(true);
                uqaVar.z0.setEnabled(true);
                return;
        }
    }
}
