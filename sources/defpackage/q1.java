package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends u11 {
    public oh6 d;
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
        dd6 dd6Var = t1Var.F;
        oh6 oh6Var = t1Var.H;
        if (oh6Var != null) {
            dd6Var.m(oh6Var, true);
        }
        oh6 j = dd6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int u0 = eyb.u0(eyb.we, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.h(eyb.p1(0.8f, u0), eyb.p1(1.3f, u0), eyb.p1(1.0f, u0), eyb.p1(4.0f, u0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        dd6Var.b(this.d, null);
    }
}
