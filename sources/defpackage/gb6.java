package defpackage;

import android.widget.FrameLayout;
public final class gb6 implements lz3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public gb6(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                zb6 zb6Var = (zb6) frameLayout;
                pc8 pc8Var = zb6Var.Z0;
                if (g9bVar == zb6Var.k1) {
                    zb6Var.k1 = null;
                    if (!z2) {
                        pc8Var.setVisibility(8);
                    }
                    pc8Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                zb6 zb6Var2 = (zb6) frameLayout;
                lb6 lb6Var = zb6Var2.l1;
                if (g9bVar == zb6Var2.r1) {
                    zb6Var2.r1 = null;
                    if (!z2) {
                        lb6Var.setVisibility(8);
                        vn8.e(zb6Var2.u1).g();
                        lb6Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                mf7 mf7Var = (mf7) frameLayout;
                if (!z) {
                    mf7Var.P = null;
                    if (!z2) {
                        i = 0;
                    }
                    mf7Var.setVisibility(i);
                    if (mf7Var.S && z2) {
                        mf7Var.S = false;
                        mf7Var.b.setLayoutManager(mf7Var.getNeededLayoutManager());
                        mf7Var.N = true;
                        mf7Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
