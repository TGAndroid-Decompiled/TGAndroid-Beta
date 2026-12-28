package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class p1 extends d21 {
    public qh6 d;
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
        nm.i3(b1Var, j);
    }

    @Override
    public final void d() {
        s1 s1Var = this.h;
        hd6 hd6Var = s1Var.I;
        qh6 qh6Var = s1Var.K;
        if (qh6Var != null) {
            hd6Var.m(qh6Var, true);
        }
        qh6 j = hd6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = aje.u0(aje.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(aje.q1(0.8f, u0), aje.q1(1.3f, u0), aje.q1(1.0f, u0), aje.q1(4.0f, u0));
        this.d.x.setStrokeWidth(nm.O(1.25f));
        hd6Var.b(this.d, null);
    }
}
