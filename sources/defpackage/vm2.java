package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class vm2 implements h5d {
    public final byte a;
    public int b;
    public final View c;

    public vm2(View view, byte b) {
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
                i99 i99Var = (i99) this.c;
                ProfileActivity profileActivity = i99Var.n;
                int k = profileActivity.r0.H0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                i99Var.a(z);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        cn.h3(new h99(i99Var, (byte) 0), 500L);
                        return;
                    } else {
                        i99Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        ka5 ka5Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((pa9) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                ka5Var = ((e) ((i99) view).n).glassEngine;
                ka5Var.g();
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
        pa9 pa9Var = (pa9) this.c;
        if (pa9Var.A0 != null) {
            int currentItem = pa9Var.getCurrentItem();
            int k = pa9Var.A0.k(currentItem) + pa9Var.A0.j();
            if (currentItem != k) {
                pa9Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
