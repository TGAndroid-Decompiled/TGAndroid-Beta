package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class uu8 implements j05, tz4 {
    public final ll0 a;

    public uu8(ll0 ll0Var) {
        this.a = ll0Var;
    }

    @Override
    public final int a() {
        return ((tz4) b()).a();
    }

    public final j05 b() {
        i05 f = sz4.f();
        boolean z = f.a;
        ll0 ll0Var = this.a;
        if (!z) {
            return ll0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return ll0Var.a;
        }
        return ll0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((tz4) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((tz4) b()).f();
    }

    @Override
    public final int g() {
        return ((tz4) b()).g();
    }

    @Override
    public final boolean h() {
        j05 b = b();
        if ((b instanceof tz4) && ((tz4) b).h()) {
            return true;
        }
        return false;
    }
}
