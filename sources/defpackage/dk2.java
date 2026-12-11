package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dk2 implements kqc {
    public final byte a;
    public int b;
    public final View c;

    public dk2(View view, byte b) {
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
                wz8 wz8Var = (wz8) this.c;
                ProfileActivity profileActivity = wz8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                wz8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        am.g3(new ok8(wz8Var, (byte) 22), 500L);
                        return;
                    } else {
                        wz8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        y35 y35Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((e19) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                y35Var = ((e) ((wz8) view).n).glassEngine;
                y35Var.g();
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
        e19 e19Var = (e19) this.c;
        if (e19Var.x0 != null) {
            int currentItem = e19Var.getCurrentItem();
            int k = e19Var.x0.k(currentItem) + e19Var.x0.j();
            if (currentItem != k) {
                e19Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
