package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class cn0 implements sa4 {
    public final int a;
    public final sa4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ta4 h;

    public cn0(int i, sa4 sa4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = sa4Var;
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
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.D(this.a, f, -1.0f, null);
        }
    }

    @Override
    public final void G(float f, int i) {
        this.b.G(f, this.a);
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
            ta4 ta4Var = this.h;
            if (z2) {
                if (ta4Var == null) {
                    ta4 ta4Var2 = new ta4(0, this, this.c, this.d, this.e);
                    this.h = ta4Var2;
                    ta4Var = ta4Var2;
                }
                ta4Var.a(f);
                return;
            }
            if (ta4Var != null) {
                ta4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                sa4 sa4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    sa4Var.D(i2, f, -1.0f, null);
                }
                sa4Var.G(f, i2);
            }
        }
    }

    public cn0(int i, sa4 sa4Var, j63 j63Var, long j) {
        this(i, sa4Var, j63Var, j, false);
    }

    public cn0(long j, View view, Interpolator interpolator) {
        this(0, new bn0(view), interpolator, j, false);
    }
}
