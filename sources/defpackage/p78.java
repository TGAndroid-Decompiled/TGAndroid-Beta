package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class p78 implements p69 {
    public final m88 a;

    public p78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        m88 m88Var = this.a;
        if (!z) {
            m88Var.d0(new tc7(this, view, e79Var, z, z2));
        } else {
            ij.X(m88Var.m2, m88Var.l1, 1, new zv1(this, z, e79Var, view));
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return this.a.G0();
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        m88 m88Var = this.a;
        Paint paint = m88Var.X1;
        ep epVar = m88Var.z1;
        float f4 = -f2;
        float f5 = -f3;
        epVar.i(f4, f5, m88Var.getMeasuredWidth() + f4, m88Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) epVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) epVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void k() {
        ((teb) this.a.A1).b(false);
    }

    @Override
    public final boolean n() {
        return false;
    }
}
