package defpackage;

import android.widget.FrameLayout;
public final class r16 implements pu3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public r16(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(ata ataVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                j26 j26Var = (j26) frameLayout;
                a28 a28Var = j26Var.Z0;
                if (ataVar == j26Var.k1) {
                    j26Var.k1 = null;
                    if (!z2) {
                        a28Var.setVisibility(8);
                    }
                    a28Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                j26 j26Var2 = (j26) frameLayout;
                w16 w16Var = j26Var2.l1;
                if (ataVar == j26Var2.r1) {
                    j26Var2.r1 = null;
                    if (!z2) {
                        w16Var.setVisibility(8);
                        jc8.e(j26Var2.u1).g();
                        w16Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                l57 l57Var = (l57) frameLayout;
                if (!z) {
                    l57Var.P = null;
                    if (!z2) {
                        i = 0;
                    }
                    l57Var.setVisibility(i);
                    if (l57Var.S && z2) {
                        l57Var.S = false;
                        l57Var.b.setLayoutManager(l57Var.getNeededLayoutManager());
                        l57Var.N = true;
                        l57Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
