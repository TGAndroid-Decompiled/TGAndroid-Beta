package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class fn0 implements v94 {
    public final int a;
    public final v94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public w94 h;

    public fn0(int i, v94 v94Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = v94Var;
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
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (this.e != f) {
            this.e = f;
            this.b.B(this.a, f, -1.0f, null);
        }
    }

    @Override
    public final void X(float f, int i) {
        this.b.X(f, this.a);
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
            w94 w94Var = this.h;
            if (z2) {
                if (w94Var == null) {
                    w94 w94Var2 = new w94(0, this, this.c, this.d, this.e);
                    this.h = w94Var2;
                    w94Var = w94Var2;
                }
                w94Var.a(f);
                return;
            }
            if (w94Var != null) {
                w94Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                v94 v94Var = this.b;
                if (i != 0) {
                    this.e = f;
                    v94Var.B(i2, f, -1.0f, null);
                }
                v94Var.X(f, i2);
            }
        }
    }

    public fn0(int i, v94 v94Var, r53 r53Var, long j) {
        this(i, v94Var, r53Var, j, false);
    }

    public fn0(long j, View view, Interpolator interpolator) {
        this(0, new en0(view), interpolator, j, false);
    }
}
