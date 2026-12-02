package defpackage;

import android.widget.FrameLayout;
public final class b26 implements ru3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public b26(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                t26 t26Var = (t26) frameLayout;
                w08 w08Var = t26Var.p1;
                if (nvaVar == t26Var.z1) {
                    t26Var.z1 = null;
                    if (!z2) {
                        w08Var.setVisibility(8);
                    }
                    w08Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                t26 t26Var2 = (t26) frameLayout;
                o26 o26Var = t26Var2.A1;
                if (nvaVar == t26Var2.G1) {
                    t26Var2.G1 = null;
                    if (!z2) {
                        o26Var.setVisibility(8);
                        ac8.e(t26Var2.J1).g();
                        o26Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                z57 z57Var = (z57) frameLayout;
                if (!z) {
                    z57Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    z57Var.setVisibility(i);
                    if (z57Var.P && z2) {
                        z57Var.P = false;
                        z57Var.b.setLayoutManager(z57Var.getNeededLayoutManager());
                        z57Var.K = true;
                        z57Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
