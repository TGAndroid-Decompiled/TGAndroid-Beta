package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class a05 implements e15, o05 {
    public final int a;
    public final b05 b;

    public a05(b05 b05Var, int i) {
        this.b = b05Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = se4.c(this.a);
        b05 b05Var = this.b;
        if (c) {
            return b05Var.s;
        }
        return b05Var.q;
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
        boolean c = se4.c(this.a);
        b05 b05Var = this.b;
        if (c) {
            return b05Var.n;
        }
        return b05Var.m;
    }

    @Override
    public final int g() {
        boolean c = se4.c(this.a);
        b05 b05Var = this.b;
        if (c) {
            return b05Var.r;
        }
        return b05Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
