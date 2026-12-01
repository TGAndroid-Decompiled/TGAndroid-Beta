package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class q1 extends x01 {
    public be6 d;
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
        q96 q96Var = t1Var.F;
        be6 be6Var = t1Var.H;
        if (be6Var != null) {
            q96Var.m(be6Var, true);
        }
        be6 j = q96.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = ctb.v0(ctb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.Z6;
        this.d.g(ctb.p1(0.8f, v0), ctb.p1(1.3f, v0), ctb.p1(1.0f, v0), ctb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(gl.O(1.25f));
        q96Var.b(this.d, null);
    }
}
