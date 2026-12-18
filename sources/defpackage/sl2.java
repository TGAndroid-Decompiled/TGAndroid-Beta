package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class sl2 implements x2d {
    public final byte a;
    public int b;
    public final View c;

    public sl2(View view, byte b) {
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
                w79 w79Var = (w79) this.c;
                ProfileActivity profileActivity = w79Var.n;
                int k = profileActivity.r0.H0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                w79Var.a(z);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        cm.g3(new pr8(w79Var, (byte) 25), 500L);
                        return;
                    } else {
                        w79Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        b95 b95Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((f99) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                b95Var = ((e) ((w79) view).n).glassEngine;
                b95Var.g();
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
        f99 f99Var = (f99) this.c;
        if (f99Var.A0 != null) {
            int currentItem = f99Var.getCurrentItem();
            int k = f99Var.A0.k(currentItem) + f99Var.A0.j();
            if (currentItem != k) {
                f99Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
