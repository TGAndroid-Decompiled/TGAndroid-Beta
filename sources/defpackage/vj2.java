package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class vj2 implements eoc {
    public final byte a;
    public int b;
    public final View c;

    public vj2(View view, byte b) {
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
                        pl.f3(new rj8(ix8Var, (byte) 15), 500L);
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
        f25 f25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((py8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                f25Var = ((e) ((ix8) view).n).glassEngine;
                f25Var.g();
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
        py8 py8Var = (py8) this.c;
        if (py8Var.x0 != null) {
            int currentItem = py8Var.getCurrentItem();
            int k = py8Var.x0.k(currentItem) + py8Var.x0.j();
            if (currentItem != k) {
                py8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
