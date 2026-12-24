package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a0b extends AnimatorListenerAdapter {
    public final byte a;
    public final a2b b;

    public a0b(a2b a2bVar, byte b) {
        this.a = b;
        this.b = a2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                a2bVar.C0 = null;
                return;
            default:
                t7 t7Var = a2bVar.e0;
                a2bVar.Y0 = null;
                boolean z = a2bVar.b1;
                w0b[] w0bVarArr = a2bVar.b0;
                int i = 4;
                if (z) {
                    w0bVarArr[1].setVisibility(8);
                    if (t7Var != null && !a2bVar.q()) {
                        if (a2bVar.y0()) {
                            i = 8;
                        }
                        a2bVar.setSearchItemVisibility(i);
                        a2bVar.f0 = 0.0f;
                    } else {
                        a2bVar.f0 = a2bVar.W(0.0f);
                        a2bVar.P1(0.0f);
                    }
                    a2bVar.L1(false);
                    a2bVar.o0 = (byte) 0;
                } else {
                    w0b w0bVar = w0bVarArr[0];
                    w0bVarArr[0] = w0bVarArr[1];
                    w0bVarArr[1] = w0bVar;
                    w0bVar.setVisibility(8);
                    if (t7Var != null && a2bVar.o0 == 2) {
                        if (a2bVar.y0()) {
                            i = 8;
                        }
                        a2bVar.setSearchItemVisibility(i);
                    }
                    a2bVar.o0 = (byte) 0;
                    a2bVar.m1(1.0f, w0bVarArr[0].y);
                    a2bVar.Y0();
                    a2bVar.v1();
                }
                a2bVar.Z0 = false;
                a2bVar.n1 = false;
                a2bVar.m1 = false;
                a2bVar.setHeaderEnabled(true);
                a2bVar.z0.setEnabled(true);
                return;
        }
    }
}
