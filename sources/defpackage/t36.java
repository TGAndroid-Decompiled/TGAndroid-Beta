package defpackage;

import android.widget.FrameLayout;
public final class t36 implements zu3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public t36(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                l46 l46Var = (l46) frameLayout;
                e38 e38Var = l46Var.V0;
                if (zxaVar == l46Var.f1) {
                    l46Var.f1 = null;
                    if (!z2) {
                        e38Var.setVisibility(8);
                    }
                    e38Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                l46 l46Var2 = (l46) frameLayout;
                g46 g46Var = l46Var2.g1;
                if (zxaVar == l46Var2.m1) {
                    l46Var2.m1 = null;
                    if (!z2) {
                        g46Var.setVisibility(8);
                        le8.e(l46Var2.p1).g();
                        g46Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                i77 i77Var = (i77) frameLayout;
                if (!z) {
                    i77Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    i77Var.setVisibility(i);
                    if (i77Var.P && z2) {
                        i77Var.P = false;
                        i77Var.b.setLayoutManager(i77Var.getNeededLayoutManager());
                        i77Var.K = true;
                        i77Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
