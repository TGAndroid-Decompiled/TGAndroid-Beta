package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends oy0 {
    public final List S1;
    public final cx4 T1;
    public jdc U1;

    public p5(Context context, trb trbVar, cx4 cx4Var, List list) {
        super(context, null, false, false, 2, trbVar);
        this.T1 = cx4Var;
        this.S1 = list;
        this.u1 = 0.2f;
        this.F1 = false;
        this.E1 = hl.M(12.0f);
        this.o1.setTitle(K0());
        J();
        this.n1.setPadding(this.u0, hl.M(9.0f), this.u0, hl.M(64.0f));
        this.n1.setOnItemClickListener(new m5((byte) 0));
        this.n1.setOverScrollMode(2);
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.setOnClickListener(new k1(this, (byte) 2));
        d51Var.i(xd6.M0(2131747550, null), false, true);
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(d51Var, d);
        this.U1.O(false);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.J0);
        this.U1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        List list = this.S1;
        if (list == null) {
            return null;
        }
        return xd6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
