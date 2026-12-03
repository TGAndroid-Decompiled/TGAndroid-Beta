package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends mz0 {
    public final List O1;
    public final uy4 P1;
    public lfc Q1;

    public p5(Context context, stb stbVar, uy4 uy4Var, List list) {
        super(context, null, false, false, 2, stbVar);
        this.P1 = uy4Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        this.k1.setTitle(E0());
        F();
        this.j1.setPadding(this.s0, pl.M(9.0f), this.s0, pl.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        b61 b61Var = new b61(stbVar, context, true);
        b61Var.setOnClickListener(new k1(this, (byte) 2));
        b61Var.i(qf6.M0(2131747545, null), false, true);
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(b61Var, d);
        this.Q1.O(false);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return qf6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
