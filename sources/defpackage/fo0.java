package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class fo0 implements kc4 {
    public final int a;
    public final kc4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public lc4 h;

    public fo0(int i, kc4 kc4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = kc4Var;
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
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.G(this.a, f, -1.0f, null);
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
            lc4 lc4Var = this.h;
            if (z2) {
                if (lc4Var == null) {
                    lc4 lc4Var2 = new lc4(0, this, this.c, this.d, this.e);
                    this.h = lc4Var2;
                    lc4Var = lc4Var2;
                }
                lc4Var.a(f);
                return;
            }
            if (lc4Var != null) {
                lc4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                kc4 kc4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    kc4Var.G(i2, f, -1.0f, null);
                }
                kc4Var.a0(f, i2);
            }
        }
    }

    @Override
    public final void a0(float f, int i) {
        this.b.a0(f, this.a);
    }

    public fo0(int i, kc4 kc4Var, h63 h63Var, long j) {
        this(i, kc4Var, h63Var, j, false);
    }

    public fo0(long j, View view, Interpolator interpolator) {
        this(0, new eo0(view), interpolator, j, false);
    }
}
