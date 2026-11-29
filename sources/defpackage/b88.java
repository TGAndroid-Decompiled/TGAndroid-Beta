package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class b88 implements w69 {
    public final x88 a;

    public b88(x88 x88Var) {
        this.a = x88Var;
    }

    @Override
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        kf7 kf7Var = new kf7(this, l79Var, view, (byte) 24);
        if (!z) {
            this.a.d0(kf7Var);
        } else {
            kf7Var.run();
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        ((cfb) this.a.G1).b(false);
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void m() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
