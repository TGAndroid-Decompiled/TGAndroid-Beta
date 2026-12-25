package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class a99 implements ab5, ja5 {
    public final jo0 a;

    public a99(jo0 jo0Var) {
        this.a = jo0Var;
    }

    @Override
    public final int a() {
        return ((ja5) b()).a();
    }

    public final ab5 b() {
        za5 f = ia5.f();
        boolean z = f.a;
        jo0 jo0Var = this.a;
        if (!z) {
            return jo0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return jo0Var.a;
        }
        return jo0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((ja5) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((ja5) b()).e();
    }

    @Override
    public final int g() {
        return ((ja5) b()).g();
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        b().h(f, f2, f3, f4, canvas);
    }

    @Override
    public final boolean i() {
        ab5 b = b();
        if ((b instanceof ja5) && ((ja5) b).i()) {
            return true;
        }
        return false;
    }
}
