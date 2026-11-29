package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class b05 implements f15, p05 {
    public final int a;
    public final c05 b;

    public b05(c05 c05Var, int i) {
        this.b = c05Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = te4.c(this.a);
        c05 c05Var = this.b;
        if (c) {
            return c05Var.s;
        }
        return c05Var.q;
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
        boolean c = te4.c(this.a);
        c05 c05Var = this.b;
        if (c) {
            return c05Var.n;
        }
        return c05Var.m;
    }

    @Override
    public final int g() {
        boolean c = te4.c(this.a);
        c05 c05Var = this.b;
        if (c) {
            return c05Var.r;
        }
        return c05Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
