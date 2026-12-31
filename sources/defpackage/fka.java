package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fka extends AnimatorListenerAdapter {
    public final byte a;
    public final tla b;

    public fka(tla tlaVar, byte b) {
        this.a = b;
        this.b = tlaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.C0 = null;
                return;
            default:
                t7 t7Var = tlaVar.e0;
                tlaVar.Y0 = null;
                boolean z = tlaVar.b1;
                wka[] wkaVarArr = tlaVar.b0;
                int i = 4;
                if (z) {
                    wkaVarArr[1].setVisibility(8);
                    if (t7Var != null && !tlaVar.q()) {
                        if (tlaVar.z0()) {
                            i = 8;
                        }
                        tlaVar.setSearchItemVisibility(i);
                        tlaVar.f0 = 0.0f;
                    } else {
                        tlaVar.f0 = tlaVar.X(0.0f);
                        tlaVar.Q1(0.0f);
                    }
                    tlaVar.M1(false);
                    tlaVar.o0 = (byte) 0;
                } else {
                    wka wkaVar = wkaVarArr[0];
                    wkaVarArr[0] = wkaVarArr[1];
                    wkaVarArr[1] = wkaVar;
                    wkaVar.setVisibility(8);
                    if (t7Var != null && tlaVar.o0 == 2) {
                        if (tlaVar.z0()) {
                            i = 8;
                        }
                        tlaVar.setSearchItemVisibility(i);
                    }
                    tlaVar.o0 = (byte) 0;
                    tlaVar.n1(1.0f, wkaVarArr[0].y);
                    tlaVar.Z0();
                    tlaVar.w1();
                }
                tlaVar.Z0 = false;
                tlaVar.n1 = false;
                tlaVar.m1 = false;
                tlaVar.setHeaderEnabled(true);
                tlaVar.z0.setEnabled(true);
                return;
        }
    }
}
