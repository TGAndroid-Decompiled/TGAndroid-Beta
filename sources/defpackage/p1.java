package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;
public final class p1 extends k21 {
    public um6 d;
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
        cm.g3(b1Var, j);
    }

    @Override
    public final void d() {
        s1 s1Var = this.h;
        ji6 ji6Var = s1Var.I;
        um6 um6Var = s1Var.K;
        if (um6Var != null) {
            ji6Var.m(um6Var, true);
        }
        um6 j = ji6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = j6c.u0(j6c.we, s1Var.M);
        RectF rectF = ProfileActivity.v7;
        this.d.h(j6c.p1(0.8f, u0), j6c.p1(1.3f, u0), j6c.p1(1.0f, u0), j6c.p1(4.0f, u0));
        this.d.x.setStrokeWidth(cm.O(1.25f));
        ji6Var.b(this.d, null);
    }
}
