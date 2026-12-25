package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class tm2 implements w3d {
    public final byte a;
    public int b;
    public final View c;

    public tm2(View view, byte b) {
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
                j89 j89Var = (j89) this.c;
                ProfileActivity profileActivity = j89Var.n;
                int k = profileActivity.r0.H0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                j89Var.a(z);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        cn.h3(new s69(j89Var, (byte) 2), 500L);
                        return;
                    } else {
                        j89Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        ia5 ia5Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((q99) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                ia5Var = ((e) ((j89) view).n).glassEngine;
                ia5Var.g();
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
        q99 q99Var = (q99) this.c;
        if (q99Var.A0 != null) {
            int currentItem = q99Var.getCurrentItem();
            int k = q99Var.A0.k(currentItem) + q99Var.A0.j();
            if (currentItem != k) {
                q99Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
