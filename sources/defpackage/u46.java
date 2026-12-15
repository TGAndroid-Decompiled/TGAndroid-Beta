package defpackage;

import android.widget.FrameLayout;
public final class u46 implements qv3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public u46(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(pza pzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                m56 m56Var = (m56) frameLayout;
                o48 o48Var = m56Var.W0;
                if (pzaVar == m56Var.g1) {
                    m56Var.g1 = null;
                    if (!z2) {
                        o48Var.setVisibility(8);
                    }
                    o48Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                m56 m56Var2 = (m56) frameLayout;
                h56 h56Var = m56Var2.h1;
                if (pzaVar == m56Var2.n1) {
                    m56Var2.n1 = null;
                    if (!z2) {
                        h56Var.setVisibility(8);
                        tf8.e(m56Var2.q1).g();
                        h56Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                j87 j87Var = (j87) frameLayout;
                if (!z) {
                    j87Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    j87Var.setVisibility(i);
                    if (j87Var.P && z2) {
                        j87Var.P = false;
                        j87Var.b.setLayoutManager(j87Var.getNeededLayoutManager());
                        j87Var.K = true;
                        j87Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
