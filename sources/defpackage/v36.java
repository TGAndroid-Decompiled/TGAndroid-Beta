package defpackage;

import android.widget.FrameLayout;
public final class v36 implements bv3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public v36(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(fya fyaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                o46 o46Var = (o46) frameLayout;
                q38 q38Var = o46Var.V0;
                if (fyaVar == o46Var.f1) {
                    o46Var.f1 = null;
                    if (!z2) {
                        q38Var.setVisibility(8);
                    }
                    q38Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                o46 o46Var2 = (o46) frameLayout;
                j46 j46Var = o46Var2.g1;
                if (fyaVar == o46Var2.m1) {
                    o46Var2.m1 = null;
                    if (!z2) {
                        j46Var.setVisibility(8);
                        ue8.e(o46Var2.p1).g();
                        j46Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                u77 u77Var = (u77) frameLayout;
                if (!z) {
                    u77Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    u77Var.setVisibility(i);
                    if (u77Var.P && z2) {
                        u77Var.P = false;
                        u77Var.b.setLayoutManager(u77Var.getNeededLayoutManager());
                        u77Var.K = true;
                        u77Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
