package defpackage;

import android.widget.FrameLayout;
public final class g16 implements xt3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public g16(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                y16 y16Var = (y16) frameLayout;
                g08 g08Var = y16Var.l1;
                if (uuaVar == y16Var.v1) {
                    y16Var.v1 = null;
                    if (!z2) {
                        g08Var.setVisibility(8);
                    }
                    g08Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                y16 y16Var2 = (y16) frameLayout;
                t16 t16Var = y16Var2.w1;
                if (uuaVar == y16Var2.C1) {
                    y16Var2.C1 = null;
                    if (!z2) {
                        t16Var.setVisibility(8);
                        kb8.e(y16Var2.F1).g();
                        t16Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                f57 f57Var = (f57) frameLayout;
                if (!z) {
                    f57Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    f57Var.setVisibility(i);
                    if (f57Var.P && z2) {
                        f57Var.P = false;
                        f57Var.b.setLayoutManager(f57Var.getNeededLayoutManager());
                        f57Var.K = true;
                        f57Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
