package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends m01 {
    public zb6 d;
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
        gl.e3(c1Var, j);
    }

    @Override
    public final void d() {
        t1 t1Var = this.h;
        p76 p76Var = t1Var.F;
        zb6 zb6Var = t1Var.H;
        if (zb6Var != null) {
            p76Var.m(zb6Var, true);
        }
        zb6 j = p76.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = pqb.v0(pqb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.Z6;
        this.d.g(pqb.p1(0.8f, v0), pqb.p1(1.3f, v0), pqb.p1(1.0f, v0), pqb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(gl.O(1.25f));
        p76Var.b(this.d, null);
    }
}
