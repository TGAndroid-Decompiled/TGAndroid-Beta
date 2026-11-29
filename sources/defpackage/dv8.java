package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class dv8 implements f15, p05 {
    public final lm0 a;

    public dv8(lm0 lm0Var) {
        this.a = lm0Var;
    }

    @Override
    public final int a() {
        return ((p05) b()).a();
    }

    public final f15 b() {
        e15 f = o05.f();
        boolean z = f.a;
        lm0 lm0Var = this.a;
        if (!z) {
            return lm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return lm0Var.a;
        }
        return lm0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((p05) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((p05) b()).f();
    }

    @Override
    public final int g() {
        return ((p05) b()).g();
    }

    @Override
    public final boolean h() {
        f15 b = b();
        if ((b instanceof p05) && ((p05) b).h()) {
            return true;
        }
        return false;
    }
}
