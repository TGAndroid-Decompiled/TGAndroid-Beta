package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends u11 {
    public qg6 d;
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
        bm.g3(c1Var, j);
    }

    @Override
    public final void d() {
        t1 t1Var = this.h;
        fc6 fc6Var = t1Var.F;
        qg6 qg6Var = t1Var.H;
        if (qg6Var != null) {
            fc6Var.m(qg6Var, true);
        }
        qg6 j = fc6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int w0 = nwb.w0(nwb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.g(nwb.r1(0.8f, w0), nwb.r1(1.3f, w0), nwb.r1(1.0f, w0), nwb.r1(4.0f, w0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        fc6Var.b(this.d, null);
    }
}
