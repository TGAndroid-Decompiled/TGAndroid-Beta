package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public abstract class fw9 extends FrameLayout {
    public jn0 a;
    public final qg1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public fw9(Context context) {
        super(context);
        ?? obj = new Object();
        obj.b = Long.MIN_VALUE;
        obj.a = -1;
        this.b = obj;
    }

    public final void c(jn0 jn0Var) {
        this.b.a(jn0Var, new ui9(this, (byte) 6));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int d;
        int i2;
        int i3;
        int i4;
        int d2 = r5h.d(this.a);
        int i5 = 0;
        if (i <= 0 && d2 <= 0) {
            d = 0;
        } else {
            d = d();
        }
        jn0 jn0Var = this.a;
        if (jn0Var != null && jn0Var.n) {
            if (jn0Var.l <= 0) {
                i2 = 0;
            } else {
                i2 = an.M(((i4 - 1) << 4) + 10);
            }
        } else {
            i2 = this.e;
        }
        jn0 jn0Var2 = this.a;
        if (jn0Var2 != null && jn0Var2.o) {
            if (jn0Var2.m > 0) {
                i5 = an.M(((i3 - 1) << 4) + 10);
            }
        } else {
            i5 = this.h;
        }
        int i6 = i + d;
        int i7 = d2 + d;
        int i8 = this.d;
        int i9 = this.f;
        if (qo6.a0) {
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
        if (qo6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
