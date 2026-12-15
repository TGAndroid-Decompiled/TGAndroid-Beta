package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class je8 implements id9 {
    public final ef8 a;

    public je8(ef8 ef8Var) {
        this.a = ef8Var;
    }

    @Override
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        ua8 ua8Var = new ua8(this, xd9Var, view, (byte) 3);
        if (!z) {
            this.a.X(ua8Var);
        } else {
            ua8Var.run();
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        ((emb) this.a.r1).b(false);
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
