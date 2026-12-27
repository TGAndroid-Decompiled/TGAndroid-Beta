package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class nm2 implements noe {
    public final byte a;
    public int b;
    public final View c;

    public nm2(View view, byte b) {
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
                e99 e99Var = (e99) this.c;
                ProfileActivity profileActivity = e99Var.n;
                int k = profileActivity.r0.H0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                e99Var.a(z);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        an.i3(new d99(e99Var, (byte) 0), 500L);
                        return;
                    } else {
                        e99Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        ea5 ea5Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((la9) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                ea5Var = ((e) ((e99) view).n).glassEngine;
                ea5Var.g();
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
        la9 la9Var = (la9) this.c;
        if (la9Var.A0 != null) {
            int currentItem = la9Var.getCurrentItem();
            int k = la9Var.A0.k(currentItem) + la9Var.A0.j();
            if (currentItem != k) {
                la9Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
