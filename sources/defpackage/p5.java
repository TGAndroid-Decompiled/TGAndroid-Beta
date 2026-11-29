package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends nz0 {
    public final List S1;
    public final cx4 T1;
    public ncc U1;

    public p5(Context context, wqb wqbVar, cx4 cx4Var, List list) {
        super(context, null, false, false, 2, wqbVar);
        this.T1 = cx4Var;
        this.S1 = list;
        this.u1 = 0.2f;
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        this.o1.setTitle(K0());
        J();
        this.n1.setPadding(this.u0, hm.L(9.0f), this.u0, hm.L(64.0f));
        this.n1.setOnItemClickListener(new m5((byte) 0));
        this.n1.setOverScrollMode(2);
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.setOnClickListener(new k1(this, (byte) 2));
        c61Var.i(nd6.M0(2131747526, null), false, true);
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(c61Var, d);
        this.U1.O(false);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.J0);
        this.U1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        List list = this.S1;
        if (list == null) {
            return null;
        }
        return nd6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
