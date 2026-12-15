package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pk2 implements dsc {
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
                y09 y09Var = (y09) this.c;
                ProfileActivity profileActivity = y09Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                y09Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new dl8(y09Var, (byte) 24), 500L);
                        return;
                    } else {
                        y09Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        j45 j45Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((h29) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                j45Var = ((e) ((y09) view).n).glassEngine;
                j45Var.g();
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
        h29 h29Var = (h29) this.c;
        if (h29Var.x0 != null) {
            int currentItem = h29Var.getCurrentItem();
            int k = h29Var.x0.k(currentItem) + h29Var.x0.j();
            if (currentItem != k) {
                h29Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
