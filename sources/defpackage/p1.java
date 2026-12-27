package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class p1 extends f31 {
    public wn6 d;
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
        an.i3(b1Var, j);
    }

    @Override
    public final void d() {
        s1 s1Var = this.h;
        mj6 mj6Var = s1Var.I;
        wn6 wn6Var = s1Var.K;
        if (wn6Var != null) {
            mj6Var.m(wn6Var, true);
        }
        wn6 j = mj6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = ord.u0(ord.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(ord.q1(0.8f, u0), ord.q1(1.3f, u0), ord.q1(1.0f, u0), ord.q1(4.0f, u0));
        this.d.x.setStrokeWidth(an.O(1.25f));
        mj6Var.b(this.d, null);
    }
}
