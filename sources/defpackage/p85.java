package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
public final class p85 implements t95, c95 {
    public final int a;
    public final q85 b;

    public p85(q85 q85Var, int i) {
        this.b = q85Var;
        this.a = i;
    }

    @Override
    public final int a() {
        boolean e = nk4.e(this.a);
        q85 q85Var = this.b;
        if (e) {
            return q85Var.s;
        }
        return q85Var.q;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        this.b.b(this.a, canvas, rectF, i, f, f2);
    }

    @Override
    public final int e() {
        boolean e = nk4.e(this.a);
        q85 q85Var = this.b;
        if (e) {
            return q85Var.n;
        }
        return q85Var.m;
    }

    @Override
    public final int f() {
        boolean e = nk4.e(this.a);
        q85 q85Var = this.b;
        if (e) {
            return q85Var.r;
        }
        return q85Var.p;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.c(f, f2, f3, f4, this.a, canvas);
    }
}
