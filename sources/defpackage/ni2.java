package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ni2 implements ukc {
    public final byte a;
    public int b;
    public final View c;

    public ni2(View view, byte b) {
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
                eu8 eu8Var = (eu8) this.c;
                ProfileActivity profileActivity = eu8Var.n;
                int k = profileActivity.o0.E0.k(i);
                if (this.b != k) {
                    z = true;
                } else {
                    z = false;
                }
                eu8Var.a(z);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        gl.e3(new om8(eu8Var, (byte) 11), 500L);
                        return;
                    } else {
                        eu8Var.c();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        sz4 sz4Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((kv8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    return;
                }
                return;
            default:
                sz4Var = ((e) ((eu8) view).n).glassEngine;
                sz4Var.g();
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
        kv8 kv8Var = (kv8) this.c;
        if (kv8Var.x0 != null) {
            int currentItem = kv8Var.getCurrentItem();
            int k = kv8Var.x0.k(currentItem) + kv8Var.x0.j();
            if (currentItem != k) {
                kv8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
