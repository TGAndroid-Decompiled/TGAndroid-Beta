package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends u11 {
    public pg6 d;
    public final Layout e;
    public final ClickableSpan f;
    public final float g;
    public final t1 h;

    public q1(t1 t1Var, Layout layout, ClickableSpan clickableSpan, float f) {
        this.h = t1Var;
        this.e = layout;
        this.f = clickableSpan;
        this.g = f;
    }

    @Override
    public final void c(boolean z) {
        long j;
        c1 c1Var = new c1(this, (byte) 1);
        if (z) {
            j = 0;
        } else {
            j = 350;
        }
        am.g3(c1Var, j);
    }

    @Override
    public final void d() {
        t1 t1Var = this.h;
        ec6 ec6Var = t1Var.F;
        pg6 pg6Var = t1Var.H;
        if (pg6Var != null) {
            ec6Var.m(pg6Var, true);
        }
        pg6 j = ec6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int w0 = jwb.w0(jwb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.g(jwb.r1(0.8f, w0), jwb.r1(1.3f, w0), jwb.r1(1.0f, w0), jwb.r1(4.0f, w0));
        this.d.x.setStrokeWidth(am.O(1.25f));
        ec6Var.b(this.d, null);
    }
}
