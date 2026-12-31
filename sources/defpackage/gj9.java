package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public abstract class gj9 extends FrameLayout {
    public hm0 a;
    public final te1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public gj9(Context context) {
        super(context);
        ?? obj = new Object();
        obj.b = Long.MIN_VALUE;
        obj.a = -1;
        this.b = obj;
    }

    public final void c(hm0 hm0Var) {
        this.b.a(hm0Var, new s09(this, (byte) 10));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int d;
        int i2;
        int i3;
        int i4;
        int d2 = a8i.d(this.a);
        int i5 = 0;
        if (i <= 0 && d2 <= 0) {
            d = 0;
        } else {
            d = d();
        }
        hm0 hm0Var = this.a;
        if (hm0Var != null && hm0Var.n) {
            if (hm0Var.l <= 0) {
                i2 = 0;
            } else {
                i2 = pm.M(((i4 - 1) << 4) + 10);
            }
        } else {
            i2 = this.e;
        }
        hm0 hm0Var2 = this.a;
        if (hm0Var2 != null && hm0Var2.o) {
            if (hm0Var2.m > 0) {
                i5 = pm.M(((i3 - 1) << 4) + 10);
            }
        } else {
            i5 = this.h;
        }
        int i6 = i + d;
        int i7 = d2 + d;
        int i8 = this.d;
        int i9 = this.f;
        if (rf6.a0) {
            setPadding(i8 + i7, i2, i9 + i6, i5);
        } else {
            setPadding(i8 + i6, i2, i9 + i7, i5);
        }
    }

    public final void g(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.h = i4;
        int i5 = this.c;
        if (rf6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
