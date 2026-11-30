package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class r78 implements p69 {
    public final m88 a;

    public r78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        oe7 oe7Var = new oe7(this, e79Var, view, (byte) 29);
        if (!z) {
            this.a.d0(oe7Var);
        } else {
            oe7Var.run();
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        ((teb) this.a.A1).b(false);
        return false;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void k() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
