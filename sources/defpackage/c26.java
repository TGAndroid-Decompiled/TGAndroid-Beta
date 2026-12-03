package defpackage;

import android.widget.FrameLayout;
public final class c26 implements su3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public c26(FrameLayout frameLayout, boolean z, byte b) {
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
                u26 u26Var = (u26) frameLayout;
                w08 w08Var = u26Var.p1;
                if (nvaVar == u26Var.z1) {
                    u26Var.z1 = null;
                    if (!z2) {
                        w08Var.setVisibility(8);
                    }
                    w08Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                u26 u26Var2 = (u26) frameLayout;
                p26 p26Var = u26Var2.A1;
                if (nvaVar == u26Var2.G1) {
                    u26Var2.G1 = null;
                    if (!z2) {
                        p26Var.setVisibility(8);
                        ac8.e(u26Var2.J1).g();
                        p26Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                a67 a67Var = (a67) frameLayout;
                if (!z) {
                    a67Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    a67Var.setVisibility(i);
                    if (a67Var.P && z2) {
                        a67Var.P = false;
                        a67Var.b.setLayoutManager(a67Var.getNeededLayoutManager());
                        a67Var.K = true;
                        a67Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
