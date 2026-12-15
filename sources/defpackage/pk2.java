package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pk2 implements nsc {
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
                c19 c19Var = (c19) this.c;
                ProfileActivity profileActivity = c19Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                c19Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new hl8(c19Var, (byte) 24), 500L);
                        return;
                    } else {
                        c19Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        m45 m45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((l29) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                m45Var = ((e) ((c19) view).n).glassEngine;
                m45Var.g();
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
        l29 l29Var = (l29) this.c;
        if (l29Var.x0 != null) {
            int currentItem = l29Var.getCurrentItem();
            int k = l29Var.x0.k(currentItem) + l29Var.x0.j();
            if (currentItem != k) {
                l29Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
