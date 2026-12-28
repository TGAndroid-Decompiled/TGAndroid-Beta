package defpackage;

import android.widget.FrameLayout;
public final class b56 implements ew3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public b56(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                t56 t56Var = (t56) frameLayout;
                r48 r48Var = t56Var.Z0;
                if (xxaVar == t56Var.k1) {
                    t56Var.k1 = null;
                    if (!z2) {
                        r48Var.setVisibility(8);
                    }
                    r48Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                t56 t56Var2 = (t56) frameLayout;
                g56 g56Var = t56Var2.l1;
                if (xxaVar == t56Var2.r1) {
                    t56Var2.r1 = null;
                    if (!z2) {
                        g56Var.setVisibility(8);
                        nf8.e(t56Var2.u1).g();
                        g56Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                f87 f87Var = (f87) frameLayout;
                if (!z) {
                    f87Var.P = null;
                    if (!z2) {
                        i = 0;
                    }
                    f87Var.setVisibility(i);
                    if (f87Var.S && z2) {
                        f87Var.S = false;
                        f87Var.b.setLayoutManager(f87Var.getNeededLayoutManager());
                        f87Var.N = true;
                        f87Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
