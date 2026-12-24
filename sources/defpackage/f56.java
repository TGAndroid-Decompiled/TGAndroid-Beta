package defpackage;

import android.widget.FrameLayout;
public final class f56 implements rv3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public f56(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                y56 y56Var = (y56) frameLayout;
                d68 d68Var = y56Var.W0;
                if (l1bVar == y56Var.h1) {
                    y56Var.h1 = null;
                    if (!z2) {
                        d68Var.setVisibility(8);
                    }
                    d68Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                y56 y56Var2 = (y56) frameLayout;
                k56 k56Var = y56Var2.i1;
                if (l1bVar == y56Var2.o1) {
                    y56Var2.o1 = null;
                    if (!z2) {
                        k56Var.setVisibility(8);
                        hh8.e(y56Var2.r1).g();
                        k56Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                l97 l97Var = (l97) frameLayout;
                if (!z) {
                    l97Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    l97Var.setVisibility(i);
                    if (l97Var.P && z2) {
                        l97Var.P = false;
                        l97Var.b.setLayoutManager(l97Var.getNeededLayoutManager());
                        l97Var.K = true;
                        l97Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
