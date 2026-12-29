package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
public final class s29 implements v65, e65 {
    public final kn0 a;

    public s29(kn0 kn0Var) {
        this.a = kn0Var;
    }

    @Override
    public final int a() {
        return ((e65) b()).a();
    }

    public final v65 b() {
        u65 f = d65.f();
        boolean z = f.a;
        kn0 kn0Var = this.a;
        if (!z) {
            return kn0Var.c;
        }
        if (f.b && Build.VERSION.SDK_INT >= 33) {
            return kn0Var.a;
        }
        return kn0Var.b;
    }

    @Override
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        ((e65) b()).d(f, f2, i, canvas, rectF);
    }

    @Override
    public final int e() {
        return ((e65) b()).e();
    }

    @Override
    public final int f() {
        return ((e65) b()).f();
    }

    @Override
    public final boolean h() {
        v65 b = b();
        if ((b instanceof e65) && ((e65) b).h()) {
            return true;
        }
        return false;
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        b().n(f, f2, f3, f4, canvas);
    }
}
