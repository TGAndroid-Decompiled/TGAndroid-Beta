package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class a45 implements e55, n45 {
    public final int a;
    public final b45 b;

    public a45(b45 b45Var, int i) {
        this.b = b45Var;
        this.a = i;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int a() {
        boolean c = jo4.c(this.a);
        b45 b45Var = this.b;
        if (c) {
            return b45Var.s;
        }
        return b45Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean c = jo4.c(this.a);
        b45 b45Var = this.b;
        if (c) {
            return b45Var.n;
        }
        return b45Var.m;
    }

    @Override
    public final int f() {
        boolean c = jo4.c(this.a);
        b45 b45Var = this.b;
        if (c) {
            return b45Var.r;
        }
        return b45Var.p;
    }

    @Override
    public final boolean g() {
        return true;
    }
}
