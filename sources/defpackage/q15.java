package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class q15 implements v25, e25 {
    public final int a;
    public final r15 b;

    public q15(r15 r15Var, int i) {
        this.b = r15Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = ig4.c(this.a);
        r15 r15Var = this.b;
        if (c) {
            return r15Var.s;
        }
        return r15Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int f() {
        boolean c = ig4.c(this.a);
        r15 r15Var = this.b;
        if (c) {
            return r15Var.n;
        }
        return r15Var.m;
    }

    @Override
    public final int g() {
        boolean c = ig4.c(this.a);
        r15 r15Var = this.b;
        if (c) {
            return r15Var.r;
        }
        return r15Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
