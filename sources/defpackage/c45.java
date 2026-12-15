package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class c45 implements g55, p45 {
    public final int a;
    public final d45 b;

    public c45(d45 d45Var, int i) {
        this.b = d45Var;
        this.a = i;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int a() {
        boolean c = jo4.c(this.a);
        d45 d45Var = this.b;
        if (c) {
            return d45Var.s;
        }
        return d45Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean c = jo4.c(this.a);
        d45 d45Var = this.b;
        if (c) {
            return d45Var.n;
        }
        return d45Var.m;
    }

    @Override
    public final int f() {
        boolean c = jo4.c(this.a);
        d45 d45Var = this.b;
        if (c) {
            return d45Var.r;
        }
        return d45Var.p;
    }

    @Override
    public final boolean g() {
        return true;
    }
}
