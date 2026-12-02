package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends j11 {
    public ve6 d;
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
        ol.e3(c1Var, j);
    }

    @Override
    public final void d() {
        t1 t1Var = this.h;
        ka6 ka6Var = t1Var.F;
        ve6 ve6Var = t1Var.H;
        if (ve6Var != null) {
            ka6Var.m(ve6Var, true);
        }
        ve6 j = ka6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = xtb.v0(xtb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.Z6;
        this.d.g(xtb.p1(0.8f, v0), xtb.p1(1.3f, v0), xtb.p1(1.0f, v0), xtb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(ol.O(1.25f));
        ka6Var.b(this.d, null);
    }
}
