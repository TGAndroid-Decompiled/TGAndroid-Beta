package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class v99 implements wa5, fa5 {
    public final go0 a;

    public v99(go0 go0Var) {
        this.a = go0Var;
    }

    @Override
    public final int a() {
        return ((fa5) b()).a();
    }

    public final wa5 b() {
        va5 f = ea5.f();
        boolean z = f.a;
        go0 go0Var = this.a;
        if (!z) {
            return go0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return go0Var.a;
        }
        return go0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((fa5) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int f() {
        return ((fa5) b()).f();
    }

    @Override
    public final int g() {
        return ((fa5) b()).g();
    }

    @Override
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        b().h(f, f2, f3, f4, canvas);
    }

    @Override
    public final boolean i() {
        wa5 b = b();
        if ((b instanceof fa5) && ((fa5) b).i()) {
            return true;
        }
        return false;
    }
}
