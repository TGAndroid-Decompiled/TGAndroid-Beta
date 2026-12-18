package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class o89 implements t95, c95 {
    public final jn0 a;

    public o89(jn0 jn0Var) {
        this.a = jn0Var;
    }

    @Override
    public final int a() {
        return ((c95) b()).a();
    }

    public final t95 b() {
        s95 f = b95.f();
        boolean z = f.a;
        jn0 jn0Var = this.a;
        if (!z) {
            return jn0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return jn0Var.a;
        }
        return jn0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((c95) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((c95) b()).e();
    }

    @Override
    public final int f() {
        return ((c95) b()).f();
    }

    @Override
    public final boolean g() {
        t95 b = b();
        if ((b instanceof c95) && ((c95) b).g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        b().t(f, f2, f3, f4, canvas);
    }
}
