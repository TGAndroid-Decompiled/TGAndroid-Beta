package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class fz4 implements j05, tz4 {
    public final int a;
    public final gz4 b;

    public fz4(gz4 gz4Var, int i) {
        this.b = gz4Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = me4.c(this.a);
        gz4 gz4Var = this.b;
        if (c) {
            return gz4Var.s;
        }
        return gz4Var.q;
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
        boolean c = me4.c(this.a);
        gz4 gz4Var = this.b;
        if (c) {
            return gz4Var.n;
        }
        return gz4Var.m;
    }

    @Override
    public final int g() {
        boolean c = me4.c(this.a);
        gz4 gz4Var = this.b;
        if (c) {
            return gz4Var.r;
        }
        return gz4Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
