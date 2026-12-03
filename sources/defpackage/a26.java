package defpackage;

import android.widget.FrameLayout;
public final class a26 implements ru3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public a26(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                s26 s26Var = (s26) frameLayout;
                v08 v08Var = s26Var.p1;
                if (mvaVar == s26Var.z1) {
                    s26Var.z1 = null;
                    if (!z2) {
                        v08Var.setVisibility(8);
                    }
                    v08Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                s26 s26Var2 = (s26) frameLayout;
                n26 n26Var = s26Var2.A1;
                if (mvaVar == s26Var2.G1) {
                    s26Var2.G1 = null;
                    if (!z2) {
                        n26Var.setVisibility(8);
                        zb8.e(s26Var2.J1).g();
                        n26Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                y57 y57Var = (y57) frameLayout;
                if (!z) {
                    y57Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    y57Var.setVisibility(i);
                    if (y57Var.P && z2) {
                        y57Var.P = false;
                        y57Var.b.setLayoutManager(y57Var.getNeededLayoutManager());
                        y57Var.K = true;
                        y57Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
