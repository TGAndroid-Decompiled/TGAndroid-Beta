package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class nm8 implements am9 {
    public final jn8 a;

    public nm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override
    public final boolean A() {
        return this.a.A0();
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        jn8 jn8Var = this.a;
        Paint paint = jn8Var.R1;
        fr frVar = jn8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        frVar.j(f4, f5, jn8Var.getMeasuredWidth() + f4, jn8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) frVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) frVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void M() {
        ((cwb) this.a.u1).b(false);
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        jn8 jn8Var = this.a;
        if (!z) {
            jn8Var.X(new sp7(this, view, pm9Var, z, z2));
        } else {
            el.X(jn8Var.g2, jn8Var.f1, 1, new yy1(this, z, pm9Var, view));
        }
    }

    @Override
    public final boolean z() {
        return true;
    }
}
