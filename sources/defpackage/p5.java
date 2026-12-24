package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends sz0 {
    public final List O1;
    public final h05 P1;
    public jmc Q1;

    public p5(Context context, k0c k0cVar, h05 h05Var, List list) {
        super(context, null, false, false, 2, k0cVar);
        this.P1 = h05Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.k1.setTitle(F0());
        F();
        this.j1.setPadding(this.s0, bm.M(9.0f), this.s0, bm.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        l61 l61Var = new l61(k0cVar, context, true);
        l61Var.setOnClickListener(new k1(this, (byte) 2));
        l61Var.i(wi6.M0(2131747424, null), false, true);
        FrameLayout.LayoutParams d = n6f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(l61Var, d);
        this.Q1.O(false);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return wi6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
