package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rza extends AnimatorListenerAdapter {
    public final byte a;
    public final s1b b;

    public rza(s1b s1bVar, byte b) {
        this.a = b;
        this.b = s1bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                s1bVar.C0 = null;
                return;
            default:
                t7 t7Var = s1bVar.e0;
                s1bVar.Y0 = null;
                boolean z = s1bVar.b1;
                o0b[] o0bVarArr = s1bVar.b0;
                int i = 4;
                if (z) {
                    o0bVarArr[1].setVisibility(8);
                    if (t7Var != null && !s1bVar.q()) {
                        if (s1bVar.y0()) {
                            i = 8;
                        }
                        s1bVar.setSearchItemVisibility(i);
                        s1bVar.f0 = 0.0f;
                    } else {
                        s1bVar.f0 = s1bVar.W(0.0f);
                        s1bVar.P1(0.0f);
                    }
                    s1bVar.L1(false);
                    s1bVar.o0 = (byte) 0;
                } else {
                    o0b o0bVar = o0bVarArr[0];
                    o0bVarArr[0] = o0bVarArr[1];
                    o0bVarArr[1] = o0bVar;
                    o0bVar.setVisibility(8);
                    if (t7Var != null && s1bVar.o0 == 2) {
                        if (s1bVar.y0()) {
                            i = 8;
                        }
                        s1bVar.setSearchItemVisibility(i);
                    }
                    s1bVar.o0 = (byte) 0;
                    s1bVar.m1(1.0f, o0bVarArr[0].y);
                    s1bVar.Y0();
                    s1bVar.v1();
                }
                s1bVar.Z0 = false;
                s1bVar.n1 = false;
                s1bVar.m1 = false;
                s1bVar.setHeaderEnabled(true);
                s1bVar.z0.setEnabled(true);
                return;
        }
    }
}
