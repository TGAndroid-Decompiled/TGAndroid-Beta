package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class hj2 implements fnc {
    public final byte a;
    public int b;
    public final View c;

    public hj2(View view, byte b) {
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
                qw8 qw8Var = (qw8) this.c;
                ProfileActivity profileActivity = qw8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                qw8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        gl.e3(new dl8(qw8Var, (byte) 13), 500L);
                        return;
                    } else {
                        qw8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        k15 k15Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((wx8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                k15Var = ((e) ((qw8) view).n).glassEngine;
                k15Var.g();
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
        wx8 wx8Var = (wx8) this.c;
        if (wx8Var.x0 != null) {
            int currentItem = wx8Var.getCurrentItem();
            int k = wx8Var.x0.k(currentItem) + wx8Var.x0.j();
            if (currentItem != k) {
                wx8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
