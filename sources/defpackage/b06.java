package defpackage;

import android.widget.FrameLayout;
public final class b06 implements yt3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public b06(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                t06 t06Var = (t06) frameLayout;
                fy7 fy7Var = t06Var.l1;
                if (qsaVar == t06Var.v1) {
                    t06Var.v1 = null;
                    if (!z2) {
                        fy7Var.setVisibility(8);
                    }
                    fy7Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                t06 t06Var2 = (t06) frameLayout;
                o06 o06Var = t06Var2.w1;
                if (qsaVar == t06Var2.C1) {
                    t06Var2.C1 = null;
                    if (!z2) {
                        o06Var.setVisibility(8);
                        j98.e(t06Var2.F1).g();
                        o06Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                z37 z37Var = (z37) frameLayout;
                if (!z) {
                    z37Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    z37Var.setVisibility(i);
                    if (z37Var.P && z2) {
                        z37Var.P = false;
                        z37Var.b.setLayoutManager(z37Var.getNeededLayoutManager());
                        z37Var.K = true;
                        z37Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
