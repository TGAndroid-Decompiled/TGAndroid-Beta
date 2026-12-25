package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class ep0 implements fg4 {
    public final int a;
    public final fg4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public gg4 h;

    public ep0(int i, fg4 fg4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = fg4Var;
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

    public final void a(boolean z, boolean z2) {
        float f;
        if (this.f != z || !z2) {
            this.f = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            gg4 gg4Var = this.h;
            if (z2) {
                if (gg4Var == null) {
                    gg4 gg4Var2 = new gg4(0, this, this.c, this.d, this.e);
                    this.h = gg4Var2;
                    gg4Var = gg4Var2;
                }
                gg4Var.a(f);
                return;
            }
            if (gg4Var != null) {
                gg4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                fg4 fg4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    fg4Var.w(i2, f, -1.0f, null);
                }
                fg4Var.u0(f, i2);
            }
        }
    }

    @Override
    public final void u0(float f, int i) {
        this.b.u0(f, this.a);
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.w(this.a, f, -1.0f, null);
        }
    }

    public ep0(int i, fg4 fg4Var, k93 k93Var, long j) {
        this(i, fg4Var, k93Var, j, false);
    }

    public ep0(long j, View view, Interpolator interpolator) {
        this(0, new dp0(view), interpolator, j, false);
    }
}
