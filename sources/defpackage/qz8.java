package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class qz8 implements l35, u25 {
    public final nm0 a;

    public qz8(nm0 nm0Var) {
        this.a = nm0Var;
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        b().B(f, f2, f3, f4, canvas);
    }

    @Override
    public final int a() {
        return ((u25) b()).a();
    }

    public final l35 b() {
        k35 f = t25.f();
        boolean z = f.a;
        nm0 nm0Var = this.a;
        if (!z) {
            return nm0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return nm0Var.a;
        }
        return nm0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((u25) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((u25) b()).e();
    }

    @Override
    public final int f() {
        return ((u25) b()).f();
    }

    @Override
    public final boolean g() {
        l35 b = b();
        if ((b instanceof u25) && ((u25) b).g()) {
            return true;
        }
        return false;
    }
}
