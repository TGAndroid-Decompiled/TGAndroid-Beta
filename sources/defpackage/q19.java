package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class q19 implements b55, k45 {
    public final tm0 a;

    public q19(tm0 tm0Var) {
        this.a = tm0Var;
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        b().J(f, f2, f3, f4, canvas);
    }

    @Override
    public final int a() {
        return ((k45) b()).a();
    }

    public final b55 b() {
        a55 f = j45.f();
        boolean z = f.a;
        tm0 tm0Var = this.a;
        if (!z) {
            return tm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return tm0Var.a;
        }
        return tm0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((k45) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((k45) b()).e();
    }

    @Override
    public final int f() {
        return ((k45) b()).f();
    }

    @Override
    public final boolean g() {
        b55 b = b();
        if ((b instanceof k45) && ((k45) b).g()) {
            return true;
        }
        return false;
    }
}
