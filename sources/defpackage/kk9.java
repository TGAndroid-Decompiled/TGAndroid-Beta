package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public abstract class kk9 extends FrameLayout {
    public kl0 a;
    public final te1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public kk9(Context context) {
        super(context);
        ?? obj = new Object();
        obj.b = Long.MIN_VALUE;
        obj.a = -1;
        this.b = obj;
    }

    public final void c(kl0 kl0Var) {
        this.b.a(kl0Var, new jk9(this, (byte) 0));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int d;
        int i2;
        int i3;
        int i4;
        int d2 = k4f.d(this.a);
        int i5 = 0;
        if (i <= 0 && d2 <= 0) {
            d = 0;
        } else {
            d = d();
        }
        kl0 kl0Var = this.a;
        if (kl0Var != null && kl0Var.n) {
            if (kl0Var.l <= 0) {
                i2 = 0;
            } else {
                i2 = pl.M(((i4 - 1) << 4) + 10);
            }
        } else {
            i2 = this.e;
        }
        kl0 kl0Var2 = this.a;
        if (kl0Var2 != null && kl0Var2.o) {
            if (kl0Var2.m > 0) {
                i5 = pl.M(((i3 - 1) << 4) + 10);
            }
        } else {
            i5 = this.h;
        }
        int i6 = i + d;
        int i7 = d2 + d;
        int i8 = this.d;
        int i9 = this.f;
        if (qf6.a0) {
            setPadding(i8 + i7, i2, i9 + i6, i5);
        } else {
            setPadding(i8 + i6, i2, i9 + i7, i5);
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.h = i4;
        int i5 = this.c;
        if (qf6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
