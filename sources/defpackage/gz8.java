package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class gz8 implements f35, o25 {
    public final jm0 a;

    public gz8(jm0 jm0Var) {
        this.a = jm0Var;
    }

    @Override
    public final int a() {
        return ((o25) b()).a();
    }

    public final f35 b() {
        e35 f = n25.f();
        boolean z = f.a;
        jm0 jm0Var = this.a;
        if (!z) {
            return jm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return jm0Var.a;
        }
        return jm0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((o25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        b().e(f, f2, f3, f4, canvas);
    }

    @Override
    public final int f() {
        return ((o25) b()).f();
    }

    @Override
    public final int g() {
        return ((o25) b()).g();
    }

    @Override
    public final boolean h() {
        f35 b = b();
        if ((b instanceof o25) && ((o25) b).h()) {
            return true;
        }
        return false;
    }
}
