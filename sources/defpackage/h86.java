package defpackage;

import android.view.View;
public final class h86 {
    public final byte a = 0;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Object f;

    public h86(wjc wjcVar, int i, int i2, boolean z, boolean z2) {
        this.f = wjcVar;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final void a() {
        int j;
        boolean z = this.d;
        is2 is2Var = (is2) this.f;
        if (z) {
            j = is2Var.f();
        } else {
            j = is2Var.j();
        }
        this.c = j;
    }

    public final void b(int i, View view) {
        int k;
        is2 is2Var = (is2) this.f;
        int i2 = 0;
        if (Integer.MIN_VALUE == is2Var.a) {
            k = 0;
        } else {
            k = is2Var.k() - is2Var.a;
        }
        if (k >= 0) {
            boolean z = this.d;
            is2 is2Var2 = (is2) this.f;
            if (z) {
                int a = is2Var2.a(view);
                is2 is2Var3 = (is2) this.f;
                if (Integer.MIN_VALUE != is2Var3.a) {
                    i2 = is2Var3.k() - is2Var3.a;
                }
                this.c = i2 + a;
            } else {
                this.c = is2Var2.d(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        is2 is2Var4 = (is2) this.f;
        if (z2) {
            int f = (is2Var4.f() - k) - ((is2) this.f).a(view);
            this.c = ((is2) this.f).f() - f;
            if (f > 0) {
                int b = this.c - ((is2) this.f).b(view);
                int j = ((is2) this.f).j();
                int min = b - (Math.min(((is2) this.f).d(view) - j, 0) + j);
                if (min < 0) {
                    this.c = Math.min(f, -min) + this.c;
                    return;
                }
                return;
            }
            return;
        }
        int d = is2Var4.d(view);
        int j2 = d - ((is2) this.f).j();
        this.c = d;
        if (j2 > 0) {
            int f2 = (((is2) this.f).f() - Math.min(0, (((is2) this.f).f() - k) - ((is2) this.f).a(view))) - (((is2) this.f).b(view) + d);
            if (f2 < 0) {
                this.c -= Math.min(j2, -f2);
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
            default:
                return super.toString();
        }
    }

    public h86(wjc wjcVar, int i, int i2) {
        this(wjcVar, i, i2, false, false);
    }

    public h86() {
    }
}
