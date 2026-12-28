package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class q55 implements u65, d65 {
    public final int a;
    public final r55 b;

    public q55(r55 r55Var, int i) {
        this.b = r55Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean e = rh4.e(this.a);
        r55 r55Var = this.b;
        if (e) {
            return r55Var.s;
        }
        return r55Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean e = rh4.e(this.a);
        r55 r55Var = this.b;
        if (e) {
            return r55Var.n;
        }
        return r55Var.m;
    }

    @Override
    public final int f() {
        boolean e = rh4.e(this.a);
        r55 r55Var = this.b;
        if (e) {
            return r55Var.r;
        }
        return r55Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }
}
