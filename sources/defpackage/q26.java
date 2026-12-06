package defpackage;

import android.widget.FrameLayout;
public final class q26 implements xu3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public q26(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                i36 i36Var = (i36) frameLayout;
                k28 k28Var = i36Var.V0;
                if (jxaVar == i36Var.f1) {
                    i36Var.f1 = null;
                    if (!z2) {
                        k28Var.setVisibility(8);
                    }
                    k28Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                i36 i36Var2 = (i36) frameLayout;
                d36 d36Var = i36Var2.g1;
                if (jxaVar == i36Var2.m1) {
                    i36Var2.m1 = null;
                    if (!z2) {
                        d36Var.setVisibility(8);
                        pd8.e(i36Var2.p1).g();
                        d36Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                q67 q67Var = (q67) frameLayout;
                if (!z) {
                    q67Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    q67Var.setVisibility(i);
                    if (q67Var.P && z2) {
                        q67Var.P = false;
                        q67Var.b.setLayoutManager(q67Var.getNeededLayoutManager());
                        q67Var.K = true;
                        q67Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
