package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pk2 implements psc {
    public final byte a;
    public int b;
    public final View c;

    public pk2(View view, byte b) {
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
                e19 e19Var = (e19) this.c;
                ProfileActivity profileActivity = e19Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                e19Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new il8(e19Var, (byte) 25), 500L);
                        return;
                    } else {
                        e19Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        o45 o45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((n29) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                o45Var = ((e) ((e19) view).n).glassEngine;
                o45Var.g();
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
        n29 n29Var = (n29) this.c;
        if (n29Var.x0 != null) {
            int currentItem = n29Var.getCurrentItem();
            int k = n29Var.x0.k(currentItem) + n29Var.x0.j();
            if (currentItem != k) {
                n29Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
