package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class l35 implements q45, z35 {
    public final int a;
    public final m35 b;

    public l35(m35 m35Var, int i) {
        this.b = m35Var;
        this.a = i;
    }

    @Override
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(canvas, this.a, f, f2, f3, f4);
    }

    @Override
    public final int a() {
        boolean c = ah4.c(this.a);
        m35 m35Var = this.b;
        if (c) {
            return m35Var.s;
        }
        return m35Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean c = ah4.c(this.a);
        m35 m35Var = this.b;
        if (c) {
            return m35Var.n;
        }
        return m35Var.m;
    }

    @Override
    public final int f() {
        boolean c = ah4.c(this.a);
        m35 m35Var = this.b;
        if (c) {
            return m35Var.r;
        }
        return m35Var.p;
    }

    @Override
    public final boolean g() {
        return true;
    }
}
