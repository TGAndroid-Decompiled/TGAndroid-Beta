package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class cc8 implements ya9 {
    public final wc8 a;

    public cc8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        bc8 bc8Var = new bc8(this, nb9Var, view, (byte) 0);
        if (!z) {
            this.a.f0(bc8Var);
        } else {
            bc8Var.run();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        ((ljb) this.a.K1).b(false);
        return false;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void s() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
