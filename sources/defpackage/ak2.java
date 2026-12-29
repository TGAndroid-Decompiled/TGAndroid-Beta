package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ak2 implements yif {
    public final byte a;
    public int b;
    public final View c;

    public ak2(View view, byte b) {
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
                b29 b29Var = (b29) this.c;
                ProfileActivity profileActivity = b29Var.n;
                int k = profileActivity.r0.H0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                b29Var.a(z);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.z()) {
                        nm.i3(new gz8(b29Var, (byte) 5), 500L);
                        return;
                    } else {
                        b29Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        d65 d65Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((j39) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                d65Var = ((e) ((b29) view).n).glassEngine;
                d65Var.g();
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
        j39 j39Var = (j39) this.c;
        if (j39Var.A0 != null) {
            int currentItem = j39Var.getCurrentItem();
            int k = j39Var.A0.k(currentItem) + j39Var.A0.j();
            if (currentItem != k) {
                j39Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
