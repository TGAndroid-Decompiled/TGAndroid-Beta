package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends j11 {
    public final List R1;
    public final g55 S1;
    public jtc T1;

    public p5(Context context, z6c z6cVar, g55 g55Var, List list) {
        super(context, null, false, false, 2, z6cVar);
        this.S1 = g55Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.n1.setTitle(F0());
        E();
        this.m1.setPadding(this.v0, cn.M(9.0f), this.v0, cn.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        this.m1.setOverScrollMode(2);
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.setOnClickListener(new j1(this, (byte) 2));
        d81Var.i(uo6.M0(2131747396, null), false, true);
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(d81Var, d);
        this.T1.O(false);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.K0);
        this.T1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return uo6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
