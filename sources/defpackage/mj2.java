package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class mj2 implements flc {
    public final byte a;
    public int b;
    public final View c;

    public mj2(View view, byte b) {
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
                nu8 nu8Var = (nu8) this.c;
                ProfileActivity profileActivity = nu8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                nu8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        hm.d3(new aj8(nu8Var, (byte) 12), 500L);
                        return;
                    } else {
                        nu8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        o05 o05Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((tv8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                o05Var = ((e) ((nu8) view).n).glassEngine;
                o05Var.g();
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
        tv8 tv8Var = (tv8) this.c;
        if (tv8Var.x0 != null) {
            int currentItem = tv8Var.getCurrentItem();
            int k = tv8Var.x0.k(currentItem) + tv8Var.x0.j();
            if (currentItem != k) {
                tv8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
