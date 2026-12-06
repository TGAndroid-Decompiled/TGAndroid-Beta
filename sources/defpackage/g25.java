package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class g25 implements l35, u25 {
    public final int a;
    public final h25 b;

    public g25(h25 h25Var, int i) {
        this.b = h25Var;
        this.a = i;
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int a() {
        boolean c = xg4.c(this.a);
        h25 h25Var = this.b;
        if (c) {
            return h25Var.s;
        }
        return h25Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean c = xg4.c(this.a);
        h25 h25Var = this.b;
        if (c) {
            return h25Var.n;
        }
        return h25Var.m;
    }

    @Override
    public final int f() {
        boolean c = xg4.c(this.a);
        h25 h25Var = this.b;
        if (c) {
            return h25Var.r;
        }
        return h25Var.p;
    }

    @Override
    public final boolean g() {
        return true;
    }
}
