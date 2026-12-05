package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends k11 {
    public gf6 d;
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
        pl.f3(c1Var, j);
    }

    @Override
    public final void d() {
        t1 t1Var = this.h;
        va6 va6Var = t1Var.F;
        gf6 gf6Var = t1Var.H;
        if (gf6Var != null) {
            va6Var.m(gf6Var, true);
        }
        gf6 j = va6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = lvb.v0(lvb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.a7;
        this.d.g(lvb.p1(0.8f, v0), lvb.p1(1.3f, v0), lvb.p1(1.0f, v0), lvb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(pl.O(1.25f));
        va6Var.b(this.d, null);
    }
}
