package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class a25 implements f35, o25 {
    public final int a;
    public final b25 b;

    public a25(b25 b25Var, int i) {
        this.b = b25Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean c = tg4.c(this.a);
        b25 b25Var = this.b;
        if (c) {
            return b25Var.s;
        }
        return b25Var.q;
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
        boolean c = tg4.c(this.a);
        b25 b25Var = this.b;
        if (c) {
            return b25Var.n;
        }
        return b25Var.m;
    }

    @Override
    public final int g() {
        boolean c = tg4.c(this.a);
        b25 b25Var = this.b;
        if (c) {
            return b25Var.r;
        }
        return b25Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }
}
