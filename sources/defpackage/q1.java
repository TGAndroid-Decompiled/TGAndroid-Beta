package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends p11 {
    public lf6 d;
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
        ul.f3(c1Var, j);
    }

    @Override
    public final void d() {
        t1 t1Var = this.h;
        ab6 ab6Var = t1Var.F;
        lf6 lf6Var = t1Var.H;
        if (lf6Var != null) {
            ab6Var.m(lf6Var, true);
        }
        lf6 j = ab6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int w0 = svb.w0(svb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.g(svb.r1(0.8f, w0), svb.r1(1.3f, w0), svb.r1(1.0f, w0), svb.r1(4.0f, w0));
        this.d.x.setStrokeWidth(ul.O(1.25f));
        ab6Var.b(this.d, null);
    }
}
