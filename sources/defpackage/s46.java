package defpackage;

import android.widget.FrameLayout;
public final class s46 implements qv3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public s46(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(nza nzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                k56 k56Var = (k56) frameLayout;
                m48 m48Var = k56Var.W0;
                if (nzaVar == k56Var.g1) {
                    k56Var.g1 = null;
                    if (!z2) {
                        m48Var.setVisibility(8);
                    }
                    m48Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                k56 k56Var2 = (k56) frameLayout;
                f56 f56Var = k56Var2.h1;
                if (nzaVar == k56Var2.n1) {
                    k56Var2.n1 = null;
                    if (!z2) {
                        f56Var.setVisibility(8);
                        rf8.e(k56Var2.q1).g();
                        f56Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                h87 h87Var = (h87) frameLayout;
                if (!z) {
                    h87Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    h87Var.setVisibility(i);
                    if (h87Var.P && z2) {
                        h87Var.P = false;
                        h87Var.b.setLayoutManager(h87Var.getNeededLayoutManager());
                        h87Var.K = true;
                        h87Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
