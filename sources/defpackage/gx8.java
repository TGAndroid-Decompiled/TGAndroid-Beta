package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class gx8 implements c25, l15 {
    public final wl0 a;

    public gx8(wl0 wl0Var) {
        this.a = wl0Var;
    }

    @Override
    public final int a() {
        return ((l15) b()).a();
    }

    public final c25 b() {
        b25 f = k15.f();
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
        ((l15) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((l15) b()).f();
    }

    @Override
    public final int g() {
        return ((l15) b()).g();
    }

    @Override
    public final boolean h() {
        c25 b = b();
        if ((b instanceof l15) && ((l15) b).h()) {
            return true;
        }
        return false;
    }
}
