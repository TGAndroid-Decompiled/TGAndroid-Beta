package defpackage;

import android.widget.FrameLayout;
public final class r46 implements pv3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public r46(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j56 j56Var = (j56) frameLayout;
                l48 l48Var = j56Var.W0;
                if (mzaVar == j56Var.g1) {
                    j56Var.g1 = null;
                    if (!z2) {
                        l48Var.setVisibility(8);
                    }
                    l48Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                j56 j56Var2 = (j56) frameLayout;
                e56 e56Var = j56Var2.h1;
                if (mzaVar == j56Var2.n1) {
                    j56Var2.n1 = null;
                    if (!z2) {
                        e56Var.setVisibility(8);
                        qf8.e(j56Var2.q1).g();
                        e56Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                g87 g87Var = (g87) frameLayout;
                if (!z) {
                    g87Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    g87Var.setVisibility(i);
                    if (g87Var.P && z2) {
                        g87Var.P = false;
                        g87Var.b.setLayoutManager(g87Var.getNeededLayoutManager());
                        g87Var.K = true;
                        g87Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
