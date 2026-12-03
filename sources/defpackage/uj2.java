package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uj2 implements doc {
    public final byte a;
    public int b;
    public final View c;

    public uj2(View view, byte b) {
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
                hx8 hx8Var = (hx8) this.c;
                ProfileActivity profileActivity = hx8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                hx8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        ol.e3(new qj8(hx8Var, (byte) 14), 500L);
                        return;
                    } else {
                        hx8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        d25 d25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((ny8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                d25Var = ((e) ((hx8) view).n).glassEngine;
                d25Var.g();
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
        ny8 ny8Var = (ny8) this.c;
        if (ny8Var.x0 != null) {
            int currentItem = ny8Var.getCurrentItem();
            int k = ny8Var.x0.k(currentItem) + ny8Var.x0.j();
            if (currentItem != k) {
                ny8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
