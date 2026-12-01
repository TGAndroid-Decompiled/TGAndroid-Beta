package defpackage;

import android.widget.FrameLayout;
public final class h16 implements yt3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public h16(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(tua tuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                z16 z16Var = (z16) frameLayout;
                f08 f08Var = z16Var.l1;
                if (tuaVar == z16Var.v1) {
                    z16Var.v1 = null;
                    if (!z2) {
                        f08Var.setVisibility(8);
                    }
                    f08Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                z16 z16Var2 = (z16) frameLayout;
                u16 u16Var = z16Var2.w1;
                if (tuaVar == z16Var2.C1) {
                    z16Var2.C1 = null;
                    if (!z2) {
                        u16Var.setVisibility(8);
                        jb8.e(z16Var2.F1).g();
                        u16Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                g57 g57Var = (g57) frameLayout;
                if (!z) {
                    g57Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    g57Var.setVisibility(i);
                    if (g57Var.P && z2) {
                        g57Var.P = false;
                        g57Var.b.setLayoutManager(g57Var.getNeededLayoutManager());
                        g57Var.K = true;
                        g57Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
