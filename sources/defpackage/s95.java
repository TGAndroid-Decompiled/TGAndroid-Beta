package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class s95 implements wa5, fa5 {
    public final int a;
    public final t95 b;

    public s95(t95 t95Var, int i) {
        this.b = t95Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean e = kl4.e(this.a);
        t95 t95Var = this.b;
        if (e) {
            return t95Var.s;
        }
        return t95Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int f() {
        boolean e = kl4.e(this.a);
        t95 t95Var = this.b;
        if (e) {
            return t95Var.n;
        }
        return t95Var.m;
    }

    @Override
    public final int g() {
        boolean e = kl4.e(this.a);
        t95 t95Var = this.b;
        if (e) {
            return t95Var.r;
        }
        return t95Var.p;
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }

    @Override
    public final boolean i() {
        return true;
    }
}
