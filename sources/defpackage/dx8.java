package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class dx8 implements b25, k15 {
    public final wl0 a;

    public dx8(wl0 wl0Var) {
        this.a = wl0Var;
    }

    @Override
    public final int a() {
        return ((k15) b()).a();
    }

    public final b25 b() {
        a25 f = j15.f();
        boolean z = f.a;
        wl0 wl0Var = this.a;
        if (!z) {
            return wl0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return wl0Var.a;
        }
        return wl0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((k15) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((k15) b()).f();
    }

    @Override
    public final int g() {
        return ((k15) b()).g();
    }

    @Override
    public final boolean h() {
        b25 b = b();
        if ((b instanceof k15) && ((k15) b).h()) {
            return true;
        }
        return false;
    }
}
