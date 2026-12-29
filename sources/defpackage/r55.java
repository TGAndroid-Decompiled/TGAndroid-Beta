package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class r55 implements v65, e65 {
    public final int a;
    public final s55 b;

    public r55(s55 s55Var, int i) {
        this.b = s55Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean e = sh4.e(this.a);
        s55 s55Var = this.b;
        if (e) {
            return s55Var.s;
        }
        return s55Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean e = sh4.e(this.a);
        s55 s55Var = this.b;
        if (e) {
            return s55Var.n;
        }
        return s55Var.m;
    }

    @Override
    public final int f() {
        boolean e = sh4.e(this.a);
        s55 s55Var = this.b;
        if (e) {
            return s55Var.r;
        }
        return s55Var.p;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }
}
