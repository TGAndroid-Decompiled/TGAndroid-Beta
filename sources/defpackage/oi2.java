package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class oi2 implements cmc {
    public final byte a;
    public int b;
    public final View c;

    public oi2(View view, byte b) {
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
                nv8 nv8Var = (nv8) this.c;
                ProfileActivity profileActivity = nv8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                nv8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        hl.e3(new hk8(nv8Var, (byte) 11), 500L);
                        return;
                    } else {
                        nv8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        n05 n05Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((tw8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                n05Var = ((e) ((nv8) view).n).glassEngine;
                n05Var.g();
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
        tw8 tw8Var = (tw8) this.c;
        if (tw8Var.x0 != null) {
            int currentItem = tw8Var.getCurrentItem();
            int k = tw8Var.x0.k(currentItem) + tw8Var.x0.j();
            if (currentItem != k) {
                tw8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
