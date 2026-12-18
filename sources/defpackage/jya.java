package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jya extends AnimatorListenerAdapter {
    public final byte a;
    public final m0b b;

    public jya(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.C0 = null;
                return;
            default:
                t7 t7Var = m0bVar.e0;
                m0bVar.W0 = null;
                boolean z = m0bVar.Z0;
                hza[] hzaVarArr = m0bVar.b0;
                int i = 4;
                if (z) {
                    hzaVarArr[1].setVisibility(8);
                    if (t7Var != null && !m0bVar.q()) {
                        if (m0bVar.x0()) {
                            i = 8;
                        }
                        m0bVar.setSearchItemVisibility(i);
                        m0bVar.f0 = 0.0f;
                    } else {
                        m0bVar.f0 = m0bVar.V(0.0f);
                        m0bVar.O1(0.0f);
                    }
                    m0bVar.K1(false);
                    m0bVar.o0 = (byte) 0;
                } else {
                    hza hzaVar = hzaVarArr[0];
                    hzaVarArr[0] = hzaVarArr[1];
                    hzaVarArr[1] = hzaVar;
                    hzaVar.setVisibility(8);
                    if (t7Var != null && m0bVar.o0 == 2) {
                        if (m0bVar.x0()) {
                            i = 8;
                        }
                        m0bVar.setSearchItemVisibility(i);
                    }
                    m0bVar.o0 = (byte) 0;
                    m0bVar.l1(1.0f, hzaVarArr[0].y);
                    m0bVar.X0();
                    m0bVar.u1();
                }
                m0bVar.X0 = false;
                m0bVar.l1 = false;
                m0bVar.k1 = false;
                m0bVar.setHeaderEnabled(true);
                m0bVar.z0.setEnabled(true);
                return;
        }
    }
}
