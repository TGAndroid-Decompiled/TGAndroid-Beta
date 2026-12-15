package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class he8 implements id9 {
    public final ef8 a;

    public he8(ef8 ef8Var) {
        this.a = ef8Var;
    }

    @Override
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        ef8 ef8Var = this.a;
        if (!z) {
            ef8Var.X(new ni7(this, view, xd9Var, z, z2));
        } else {
            dk.X(ef8Var.d2, ef8Var.c1, 1, new ex1(this, z, xd9Var, view));
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return this.a.A0();
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        ef8 ef8Var = this.a;
        Paint paint = ef8Var.O1;
        eq eqVar = ef8Var.q1;
        float f4 = -f2;
        float f5 = -f3;
        eqVar.j(f4, f5, ef8Var.getMeasuredWidth() + f4, ef8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) eqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void u() {
        ((emb) this.a.r1).b(false);
    }

    @Override
    public final boolean y() {
        return false;
    }
}
