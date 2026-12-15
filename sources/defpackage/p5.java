package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends wz0 {
    public final List O1;
    public final a05 P1;
    public rjc Q1;

    public p5(Context context, yxb yxbVar, a05 a05Var, List list) {
        super(context, null, false, false, 2, yxbVar);
        this.P1 = a05Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.k1.setTitle(E0());
        G();
        this.j1.setPadding(this.s0, bm.M(9.0f), this.s0, bm.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        o61 o61Var = new o61(yxbVar, context, true);
        o61Var.setOnClickListener(new k1(this, (byte) 2));
        o61Var.i(hi6.M0(2131747473, null), false, true);
        FrameLayout.LayoutParams d = h3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(o61Var, d);
        this.Q1.O(false);
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return hi6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
