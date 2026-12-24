package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class bg8 implements gf9 {
    public final vg8 a;

    public bg8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        w38 w38Var = new w38(this, vf9Var, view, (byte) 9);
        if (!z) {
            this.a.X(w38Var);
        } else {
            w38Var.run();
        }
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean p() {
        ((hob) this.a.r1).b(false);
        return false;
    }

    @Override
    public final void y() {
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
