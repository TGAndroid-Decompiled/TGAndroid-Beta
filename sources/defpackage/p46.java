package defpackage;

import android.widget.FrameLayout;
public final class p46 implements nv3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public p46(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(jza jzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                h56 h56Var = (h56) frameLayout;
                h48 h48Var = h56Var.W0;
                if (jzaVar == h56Var.g1) {
                    h56Var.g1 = null;
                    if (!z2) {
                        h48Var.setVisibility(8);
                    }
                    h48Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                h56 h56Var2 = (h56) frameLayout;
                c56 c56Var = h56Var2.h1;
                if (jzaVar == h56Var2.n1) {
                    h56Var2.n1 = null;
                    if (!z2) {
                        c56Var.setVisibility(8);
                        nf8.e(h56Var2.q1).g();
                        c56Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                d87 d87Var = (d87) frameLayout;
                if (!z) {
                    d87Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    d87Var.setVisibility(i);
                    if (d87Var.P && z2) {
                        d87Var.P = false;
                        d87Var.b.setLayoutManager(d87Var.getNeededLayoutManager());
                        d87Var.K = true;
                        d87Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
