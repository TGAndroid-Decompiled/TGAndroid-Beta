package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class s15 implements x25, g25 {
    public final int a;
    public final t15 b;

    public s15(t15 t15Var, int i) {
        this.b = t15Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = en4.c(this.a);
        t15 t15Var = this.b;
        if (c) {
            return t15Var.s;
        }
        return t15Var.q;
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
        boolean c = en4.c(this.a);
        t15 t15Var = this.b;
        if (c) {
            return t15Var.n;
        }
        return t15Var.m;
    }

    @Override
    public final int g() {
        boolean c = en4.c(this.a);
        t15 t15Var = this.b;
        if (c) {
            return t15Var.r;
        }
        return t15Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
