package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class in0 implements wa4 {
    public final int a;
    public final wa4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public xa4 h;

    public in0(int i, wa4 wa4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = wa4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.e = f;
    }

    @Override
    public final void J(float f, int i) {
        this.b.J(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        if (this.f != z || !z2) {
            this.f = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            xa4 xa4Var = this.h;
            if (z2) {
                if (xa4Var == null) {
                    xa4 xa4Var2 = new xa4(0, this, this.c, this.d, this.e);
                    this.h = xa4Var2;
                    xa4Var = xa4Var2;
                }
                xa4Var.a(f);
                return;
            }
            if (xa4Var != null) {
                xa4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                wa4 wa4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    wa4Var.q(i2, f, -1.0f, null);
                }
                wa4Var.J(f, i2);
            }
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.q(this.a, f, -1.0f, null);
        }
    }

    public in0(int i, wa4 wa4Var, n63 n63Var, long j) {
        this(i, wa4Var, n63Var, j, false);
    }

    public in0(long j, View view, Interpolator interpolator) {
        this(0, new hn0(view), interpolator, j, false);
    }
}
