package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class px8 implements b45, k35 {
    public final en0 a;

    public px8(en0 en0Var) {
        this.a = en0Var;
    }

    @Override
    public final int a() {
        return ((k35) b()).a();
    }

    public final b45 b() {
        a45 f = j35.f();
        boolean z = f.a;
        en0 en0Var = this.a;
        if (!z) {
            return en0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return en0Var.a;
        }
        return en0Var.b;
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((k35) b()).e(f, f2, i, canvas, rectF);
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        b().f(f, f2, f3, f4, canvas);
    }

    @Override
    public final int g() {
        return ((k35) b()).g();
    }

    @Override
    public final int h() {
        return ((k35) b()).h();
    }

    @Override
    public final boolean i() {
        b45 b = b();
        if ((b instanceof k35) && ((k35) b).i()) {
            return true;
        }
        return false;
    }
}
