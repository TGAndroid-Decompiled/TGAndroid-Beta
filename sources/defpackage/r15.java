package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class r15 implements w25, f25 {
    public final int a;
    public final s15 b;

    public r15(s15 s15Var, int i) {
        this.b = s15Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = jg4.c(this.a);
        s15 s15Var = this.b;
        if (c) {
            return s15Var.s;
        }
        return s15Var.q;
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
        boolean c = jg4.c(this.a);
        s15 s15Var = this.b;
        if (c) {
            return s15Var.n;
        }
        return s15Var.m;
    }

    @Override
    public final int g() {
        boolean c = jg4.c(this.a);
        s15 s15Var = this.b;
        if (c) {
            return s15Var.r;
        }
        return s15Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
