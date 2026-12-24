package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class l45 implements p55, y45 {
    public final int a;
    public final m45 b;

    public l45(m45 m45Var, int i) {
        this.b = m45Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = ho4.c(this.a);
        m45 m45Var = this.b;
        if (c) {
            return m45Var.s;
        }
        return m45Var.q;
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int g() {
        boolean c = ho4.c(this.a);
        m45 m45Var = this.b;
        if (c) {
            return m45Var.n;
        }
        return m45Var.m;
    }

    @Override
    public final int h() {
        boolean c = ho4.c(this.a);
        m45 m45Var = this.b;
        if (c) {
            return m45Var.r;
        }
        return m45Var.p;
    }

    @Override
    public final boolean i() {
        return true;
    }
}
