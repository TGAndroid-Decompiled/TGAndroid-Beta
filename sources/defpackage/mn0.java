package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
public final class mn0 implements nb4 {
    public final int a;
    public final nb4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ob4 h;

    public mn0(int i, nb4 nb4Var, Interpolator interpolator, long j, boolean z) {
        float f;
        this.a = i;
        this.b = nb4Var;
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
            ob4 ob4Var = this.h;
            if (z2) {
                if (ob4Var == null) {
                    ob4 ob4Var2 = new ob4(0, this, this.c, this.d, this.e);
                    this.h = ob4Var2;
                    ob4Var = ob4Var2;
                }
                ob4Var.a(f);
                return;
            }
            if (ob4Var != null) {
                ob4Var.c(f);
            }
            float f2 = this.e;
            if (f2 != f) {
                int i = (f2 > f ? 1 : (f2 == f ? 0 : -1));
                int i2 = this.a;
                nb4 nb4Var = this.b;
                if (i != 0) {
                    this.e = f;
                    nb4Var.y(i2, f, -1.0f, null);
                }
                nb4Var.o0(f, i2);
            }
        }
    }

    @Override
    public final void o0(float f, int i) {
        this.b.o0(f, this.a);
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.y(this.a, f, -1.0f, null);
        }
    }

    public mn0(int i, nb4 nb4Var, a73 a73Var, long j) {
        this(i, nb4Var, a73Var, j, false);
    }

    public mn0(long j, View view, Interpolator interpolator) {
        this(0, new ln0(view), interpolator, j, false);
    }
}
