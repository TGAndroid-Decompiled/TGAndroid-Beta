package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class qm0 implements z94 {
    public final int a;
    public final z94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public aa4 h;

    public qm0(int i, z94 z94Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = z94Var;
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
            aa4 aa4Var = this.h;
            if (z2) {
                if (aa4Var == null) {
                    aa4 aa4Var2 = new aa4(0, this, this.c, this.d, this.e);
                    this.h = aa4Var2;
                    aa4Var = aa4Var2;
                }
                aa4Var.a(f);
                return;
            }
            if (aa4Var != null) {
                aa4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                z94 z94Var = this.b;
                if (i != 0) {
                    this.e = f;
                    z94Var.v(i2, f, -1.0f, null);
                }
                z94Var.D(f, i2);
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.v(this.a, f, -1.0f, null);
        }
    }

    public qm0(int i, z94 z94Var, q53 q53Var, long j) {
        this(i, z94Var, q53Var, j, false);
    }

    public qm0(long j, View view, Interpolator interpolator) {
        this(0, new pm0(view), interpolator, j, false);
    }
}
