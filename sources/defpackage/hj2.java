package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hj2 implements cnc {
    public final byte a;
    public int b;
    public final View c;

    public hj2(View view, byte b) {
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
                nw8 nw8Var = (nw8) this.c;
                ProfileActivity profileActivity = nw8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                nw8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        gl.e3(new xi8(nw8Var, (byte) 15), 500L);
                        return;
                    } else {
                        nw8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        j15 j15Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((tx8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                j15Var = ((e) ((nw8) view).n).glassEngine;
                j15Var.g();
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
        tx8 tx8Var = (tx8) this.c;
        if (tx8Var.x0 != null) {
            int currentItem = tx8Var.getCurrentItem();
            int k = tx8Var.x0.k(currentItem) + tx8Var.x0.j();
            if (currentItem != k) {
                tx8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
