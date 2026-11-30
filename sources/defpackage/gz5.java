package defpackage;

import android.widget.FrameLayout;
public final class gz5 implements zs3 {
    public final byte a;
    public final FrameLayout b;
    public final boolean c;

    public gz5(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        int i = 8;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                yz5 yz5Var = (yz5) frameLayout;
                ux7 ux7Var = yz5Var.f1;
                if (hsaVar == yz5Var.p1) {
                    yz5Var.p1 = null;
                    if (!z2) {
                        ux7Var.setVisibility(8);
                    }
                    ux7Var.setMaskProvider(null);
                    return;
                }
                return;
            case 1:
                yz5 yz5Var2 = (yz5) frameLayout;
                tz5 tz5Var = yz5Var2.q1;
                if (hsaVar == yz5Var2.w1) {
                    yz5Var2.w1 = null;
                    if (!z2) {
                        tz5Var.setVisibility(8);
                        y88.e(yz5Var2.z1).g();
                        tz5Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                f37 f37Var = (f37) frameLayout;
                if (!z) {
                    f37Var.M = null;
                    if (!z2) {
                        i = 0;
                    }
                    f37Var.setVisibility(i);
                    if (f37Var.P && z2) {
                        f37Var.P = false;
                        f37Var.b.setLayoutManager(f37Var.getNeededLayoutManager());
                        f37Var.K = true;
                        f37Var.o(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
