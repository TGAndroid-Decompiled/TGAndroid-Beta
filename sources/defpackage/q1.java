package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends l11 {
    public uc6 d;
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
        hm.d3(c1Var, j);
    }

    @Override
    public final void d() {
        t1 t1Var = this.h;
        k86 k86Var = t1Var.F;
        uc6 uc6Var = t1Var.H;
        if (uc6Var != null) {
            k86Var.m(uc6Var, true);
        }
        uc6 j = k86.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = brb.v0(brb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.e7;
        this.d.g(brb.p1(0.8f, v0), brb.p1(1.3f, v0), brb.p1(1.0f, v0), brb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(hm.N(1.25f));
        k86Var.b(this.d, null);
    }
}
