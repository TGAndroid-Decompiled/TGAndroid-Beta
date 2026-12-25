package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class p1 extends j31 {
    public ao6 d;
    public final Layout e;
    public final ClickableSpan f;
    public final float g;
    public final s1 h;

    public p1(s1 s1Var, Layout layout, ClickableSpan clickableSpan, float f) {
        this.h = s1Var;
        this.e = layout;
        this.f = clickableSpan;
        this.g = f;
    }

    @Override
    public final void c(boolean z) {
        long j;
        b1 b1Var = new b1(this, (byte) 1);
        if (z) {
            j = 0;
        } else {
            j = 350;
        }
        cn.h3(b1Var, j);
    }

    @Override
    public final void d() {
        s1 s1Var = this.h;
        qj6 qj6Var = s1Var.I;
        ao6 ao6Var = s1Var.K;
        if (ao6Var != null) {
            qj6Var.m(ao6Var, true);
        }
        ao6 j = qj6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = d7c.u0(d7c.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(d7c.q1(0.8f, u0), d7c.q1(1.3f, u0), d7c.q1(1.0f, u0), d7c.q1(4.0f, u0));
        this.d.x.setStrokeWidth(cn.O(1.25f));
        qj6Var.b(this.d, null);
    }
}
