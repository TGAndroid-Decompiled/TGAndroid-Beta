package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class bl8 implements gk9 {
    public final xl8 a;

    public bl8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean E() {
        return this.a.A0();
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        xl8 xl8Var = this.a;
        Paint paint = xl8Var.R1;
        fq fqVar = xl8Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        fqVar.j(f4, f5, xl8Var.getMeasuredWidth() + f4, xl8Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) fqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        canvas.drawRect(rectF, (Paint) fqVar.a);
        canvas.drawRect(rectF, paint);
    }

    @Override
    public final void O() {
        ((bub) this.a.u1).b(false);
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        xl8 xl8Var = this.a;
        if (!z) {
            xl8Var.X(new ho7(this, view, vk9Var, z, z2));
        } else {
            ek.X(xl8Var.g2, xl8Var.f1, 1, new ay1(this, z, vk9Var, view));
        }
    }
}
