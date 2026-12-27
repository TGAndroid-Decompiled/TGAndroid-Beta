package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class bp0 implements ag4 {
    public final int a;
    public final ag4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public bg4 h;

    public bp0(int i, ag4 ag4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = ag4Var;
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
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.P(this.a, f, -1.0f, null);
        }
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
            bg4 bg4Var = this.h;
            if (z2) {
                if (bg4Var == null) {
                    bg4 bg4Var2 = new bg4(0, this, this.c, this.d, this.e);
                    this.h = bg4Var2;
                    bg4Var = bg4Var2;
                }
                bg4Var.a(f);
                return;
            }
            if (bg4Var != null) {
                bg4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                ag4 ag4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    ag4Var.P(i2, f, -1.0f, null);
                }
                ag4Var.e0(f, i2);
            }
        }
    }

    @Override
    public final void e0(float f, int i) {
        this.b.e0(f, this.a);
    }

    public bp0(int i, ag4 ag4Var, d93 d93Var, long j) {
        this(i, ag4Var, d93Var, j, false);
    }

    public bp0(long j, View view, Interpolator interpolator) {
        this(0, new ap0(view), interpolator, j, false);
    }
}
