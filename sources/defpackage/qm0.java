package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class qm0 implements y94 {
    public final int a;
    public final y94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public z94 h;

    public qm0(int i, y94 y94Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = y94Var;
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
            z94 z94Var = this.h;
            if (z2) {
                if (z94Var == null) {
                    z94 z94Var2 = new z94(0, this, this.c, this.d, this.e);
                    this.h = z94Var2;
                    z94Var = z94Var2;
                }
                z94Var.a(f);
                return;
            }
            if (z94Var != null) {
                z94Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                y94 y94Var = this.b;
                if (i != 0) {
                    this.e = f;
                    y94Var.v(i2, f, -1.0f, null);
                }
                y94Var.D(f, i2);
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (this.e != f) {
            this.e = f;
            this.b.v(this.a, f, -1.0f, null);
        }
    }

    public qm0(int i, y94 y94Var, q53 q53Var, long j) {
        this(i, y94Var, q53Var, j, false);
    }

    public qm0(long j, View view, Interpolator interpolator) {
        this(0, new pm0(view), interpolator, j, false);
    }
}
