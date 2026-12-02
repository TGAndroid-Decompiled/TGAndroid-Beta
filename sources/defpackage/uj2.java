package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uj2 implements eoc {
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
                ix8 ix8Var = (ix8) this.c;
                ProfileActivity profileActivity = ix8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                ix8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        ol.e3(new rj8(ix8Var, (byte) 14), 500L);
                        return;
                    } else {
                        ix8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        e25 e25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((oy8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                e25Var = ((e) ((ix8) view).n).glassEngine;
                e25Var.g();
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
        oy8 oy8Var = (oy8) this.c;
        if (oy8Var.x0 != null) {
            int currentItem = oy8Var.getCurrentItem();
            int k = oy8Var.x0.k(currentItem) + oy8Var.x0.j();
            if (currentItem != k) {
                oy8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
