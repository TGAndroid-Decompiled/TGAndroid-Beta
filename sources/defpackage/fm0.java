package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class fm0 implements d94 {
    public final int a;
    public final d94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public e94 h;

    public fm0(int i, d94 d94Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = d94Var;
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
    public final void B(int i, float f, float f2, e94 e94Var) {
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
            e94 e94Var = this.h;
            if (z2) {
                if (e94Var == null) {
                    e94 e94Var2 = new e94(0, this, this.c, this.d, this.e);
                    this.h = e94Var2;
                    e94Var = e94Var2;
                }
                e94Var.a(f);
                return;
            }
            if (e94Var != null) {
                e94Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                d94 d94Var = this.b;
                if (i != 0) {
                    this.e = f;
                    d94Var.B(i2, f, -1.0f, null);
                }
                d94Var.X(f, i2);
            }
        }
    }

    public fm0(int i, d94 d94Var, v43 v43Var, long j) {
        this(i, d94Var, v43Var, j, false);
    }

    public fm0(long j, View view, Interpolator interpolator) {
        this(0, new em0(view), interpolator, j, false);
    }
}
