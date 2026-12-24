package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jsa extends AnimatorListenerAdapter {
    public final byte a;
    public final kua b;

    public jsa(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                kuaVar.z0 = null;
                return;
            default:
                t7 t7Var = kuaVar.b0;
                kuaVar.V0 = null;
                boolean z = kuaVar.Y0;
                gta[] gtaVarArr = kuaVar.V;
                int i = 4;
                if (z) {
                    gtaVarArr[1].setVisibility(8);
                    if (t7Var != null && !kuaVar.q()) {
                        if (kuaVar.y0()) {
                            i = 8;
                        }
                        kuaVar.setSearchItemVisibility(i);
                        kuaVar.c0 = 0.0f;
                    } else {
                        kuaVar.c0 = kuaVar.W(0.0f);
                        kuaVar.P1(0.0f);
                    }
                    kuaVar.L1(false);
                    kuaVar.l0 = (byte) 0;
                } else {
                    gta gtaVar = gtaVarArr[0];
                    gtaVarArr[0] = gtaVarArr[1];
                    gtaVarArr[1] = gtaVar;
                    gtaVar.setVisibility(8);
                    if (t7Var != null && kuaVar.l0 == 2) {
                        if (kuaVar.y0()) {
                            i = 8;
                        }
                        kuaVar.setSearchItemVisibility(i);
                    }
                    kuaVar.l0 = (byte) 0;
                    kuaVar.m1(1.0f, gtaVarArr[0].y);
                    kuaVar.Y0();
                    kuaVar.v1();
                }
                kuaVar.W0 = false;
                kuaVar.k1 = false;
                kuaVar.j1 = false;
                kuaVar.setHeaderEnabled(true);
                kuaVar.w0.setEnabled(true);
                return;
        }
    }
}
