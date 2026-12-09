package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dk2 implements uqc {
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
                g09 g09Var = (g09) this.c;
                ProfileActivity profileActivity = g09Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                g09Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new mk8(g09Var, (byte) 24), 500L);
                        return;
                    } else {
                        g09Var.c();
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
                if (i == ((p19) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                y35Var = ((e) ((g09) view).n).glassEngine;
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
        p19 p19Var = (p19) this.c;
        if (p19Var.x0 != null) {
            int currentItem = p19Var.getCurrentItem();
            int k = p19Var.x0.k(currentItem) + p19Var.x0.j();
            if (currentItem != k) {
                p19Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
