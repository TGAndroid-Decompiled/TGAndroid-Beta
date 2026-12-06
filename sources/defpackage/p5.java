package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends rz0 {
    public final List O1;
    public final iz4 P1;
    public hhc Q1;

    public p5(Context context, nvb nvbVar, iz4 iz4Var, List list) {
        super(context, null, false, false, 2, nvbVar);
        this.P1 = iz4Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = ul.M(12.0f);
        this.k1.setTitle(E0());
        F();
        this.j1.setPadding(this.s0, ul.M(9.0f), this.s0, ul.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.setOnClickListener(new k1(this, (byte) 2));
        g61Var.i(fg6.M0(2131747506, null), false, true);
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(g61Var, d);
        this.Q1.O(false);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return fg6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
