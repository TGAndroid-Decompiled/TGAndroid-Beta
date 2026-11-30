package defpackage;

import android.widget.FrameLayout;
public final class j06 implements dt3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public j06(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(pta ptaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                b16 b16Var = (b16) frameLayout;
                bz7 bz7Var = b16Var.l1;
                if (ptaVar == b16Var.v1) {
                    b16Var.v1 = null;
                    if (!z2) {
                        bz7Var.setVisibility(8);
                    }
                    bz7Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                b16 b16Var2 = (b16) frameLayout;
                w06 w06Var = b16Var2.w1;
                if (ptaVar == b16Var2.C1) {
                    b16Var2.C1 = null;
                    if (!z2) {
                        w06Var.setVisibility(8);
                        fa8.e(b16Var2.F1).g();
                        w06Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                h47 h47Var = (h47) frameLayout;
                if (!z) {
                    h47Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    h47Var.setVisibility(i);
                    if (h47Var.P && z2) {
                        h47Var.P = false;
                        h47Var.b.setLayoutManager(h47Var.getNeededLayoutManager());
                        h47Var.K = true;
                        h47Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
