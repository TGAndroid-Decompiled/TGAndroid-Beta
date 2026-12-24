package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class h39 implements p55, y45 {
    public final sm0 a;

    public h39(sm0 sm0Var) {
        this.a = sm0Var;
    }

    @Override
    public final int a() {
        return ((y45) b()).a();
    }

    public final p55 b() {
        o55 f = x45.f();
        boolean z = f.a;
        sm0 sm0Var = this.a;
        if (!z) {
            return sm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return sm0Var.a;
        }
        return sm0Var.b;
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((y45) b()).e(f, f2, i, canvas, rectF);
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        b().f(f, f2, f3, f4, canvas);
    }

    @Override
    public final int g() {
        return ((y45) b()).g();
    }

    @Override
    public final int h() {
        return ((y45) b()).h();
    }

    @Override
    public final boolean i() {
        p55 b = b();
        if ((b instanceof y45) && ((y45) b).i()) {
            return true;
        }
        return false;
    }
}
