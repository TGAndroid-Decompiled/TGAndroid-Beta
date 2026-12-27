package defpackage;

import android.view.View;
public final class th6 {
    public mw2 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public final void a() {
        int j;
        boolean z = this.d;
        mw2 mw2Var = this.a;
        if (z) {
            j = mw2Var.f();
        } else {
            j = mw2Var.j();
        }
        this.c = j;
    }

    public final void b(int i, View view) {
        int k;
        mw2 mw2Var = this.a;
        int i2 = 0;
        if (Integer.MIN_VALUE == mw2Var.a) {
            k = 0;
        } else {
            k = mw2Var.k() - mw2Var.a;
        }
        if (k >= 0) {
            boolean z = this.d;
            mw2 mw2Var2 = this.a;
            if (z) {
                int a = mw2Var2.a(view);
                mw2 mw2Var3 = this.a;
                if (Integer.MIN_VALUE != mw2Var3.a) {
                    i2 = mw2Var3.k() - mw2Var3.a;
                }
                this.c = i2 + a;
            } else {
                this.c = mw2Var2.d(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        mw2 mw2Var4 = this.a;
        if (z2) {
            int f = (mw2Var4.f() - k) - this.a.a(view);
            this.c = this.a.f() - f;
            if (f > 0) {
                int b = this.c - this.a.b(view);
                int j = this.a.j();
                int min = b - (Math.min(this.a.d(view) - j, 0) + j);
                if (min < 0) {
                    this.c = Math.min(f, -min) + this.c;
                    return;
                }
                return;
            }
            return;
        }
        int d = mw2Var4.d(view);
        int j2 = d - this.a.j();
        this.c = d;
        if (j2 > 0) {
            int f2 = (this.a.f() - Math.min(0, (this.a.f() - k) - this.a.a(view))) - (this.a.b(view) + d);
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
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
