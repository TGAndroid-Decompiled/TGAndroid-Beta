package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class he8 implements uc9 {
    public final bf8 a;

    public he8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        o28 o28Var = new o28(this, id9Var, view, (byte) 9);
        if (!z) {
            this.a.X(o28Var);
        } else {
            o28Var.run();
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        ((hkb) this.a.u1).b(false);
        return false;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
