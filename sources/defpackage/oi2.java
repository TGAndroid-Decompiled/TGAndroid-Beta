package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class oi2 implements crf {
    public final byte a;
    public int b;
    public final View c;

    public oi2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override
    public final void a(int i) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                yw8 yw8Var = (yw8) this.c;
                ProfileActivity profileActivity = yw8Var.n;
                int k = profileActivity.r0.H0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                yw8Var.a(z);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.z()) {
                        pm.i3(new nv8(yw8Var, (byte) 2), 500L);
                        return;
                    } else {
                        yw8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        j35 j35Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((ey8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                j35Var = ((e) ((yw8) view).n).glassEngine;
                j35Var.g();
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    d();
                }
                this.b = i;
                return;
            default:
                return;
        }
    }

    public final void d() {
        ey8 ey8Var = (ey8) this.c;
        if (ey8Var.A0 != null) {
            int currentItem = ey8Var.getCurrentItem();
            int k = ey8Var.A0.k(currentItem) + ey8Var.A0.j();
            if (currentItem != k) {
                ey8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
