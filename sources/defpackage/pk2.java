package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pk2 implements wvc {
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
                q29 q29Var = (q29) this.c;
                ProfileActivity profileActivity = q29Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                q29Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.h3(new zm8(q29Var, (byte) 23), 500L);
                        return;
                    } else {
                        q29Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        x45 x45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((y39) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                x45Var = ((e) ((q29) view).n).glassEngine;
                x45Var.g();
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
        y39 y39Var = (y39) this.c;
        if (y39Var.x0 != null) {
            int currentItem = y39Var.getCurrentItem();
            int k = y39Var.x0.k(currentItem) + y39Var.x0.j();
            if (currentItem != k) {
                y39Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
