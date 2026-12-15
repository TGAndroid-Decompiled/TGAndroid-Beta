package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class on0 implements pb4 {
    public final int a;
    public final pb4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public qb4 h;

    public on0(int i, pb4 pb4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = pb4Var;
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
    public final void E(float f, int i) {
        this.b.E(f, this.a);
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
            qb4 qb4Var = this.h;
            if (z2) {
                if (qb4Var == null) {
                    qb4 qb4Var2 = new qb4(0, this, this.c, this.d, this.e);
                    this.h = qb4Var2;
                    qb4Var = qb4Var2;
                }
                qb4Var.a(f);
                return;
            }
            if (qb4Var != null) {
                qb4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                pb4 pb4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    pb4Var.u(i2, f, -1.0f, null);
                }
                pb4Var.E(f, i2);
            }
        }
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.u(this.a, f, -1.0f, null);
        }
    }

    public on0(int i, pb4 pb4Var, f73 f73Var, long j) {
        this(i, pb4Var, f73Var, j, false);
    }

    public on0(long j, View view, Interpolator interpolator) {
        this(0, new nn0(view), interpolator, j, false);
    }
}
