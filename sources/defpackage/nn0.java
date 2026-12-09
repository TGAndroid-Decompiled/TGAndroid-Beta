package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class nn0 implements ab4 {
    public final int a;
    public final ab4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public bb4 h;

    public nn0(int i, ab4 ab4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = ab4Var;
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
    public final void D(float f, int i) {
        this.b.D(f, this.a);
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
            bb4 bb4Var = this.h;
            if (z2) {
                if (bb4Var == null) {
                    bb4 bb4Var2 = new bb4(0, this, this.c, this.d, this.e);
                    this.h = bb4Var2;
                    bb4Var = bb4Var2;
                }
                bb4Var.a(f);
                return;
            }
            if (bb4Var != null) {
                bb4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                ab4 ab4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    ab4Var.t(i2, f, -1.0f, null);
                }
                ab4Var.D(f, i2);
            }
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.t(this.a, f, -1.0f, null);
        }
    }

    public nn0(int i, ab4 ab4Var, t63 t63Var, long j) {
        this(i, ab4Var, t63Var, j, false);
    }

    public nn0(long j, View view, Interpolator interpolator) {
        this(0, new mn0(view), interpolator, j, false);
    }
}
