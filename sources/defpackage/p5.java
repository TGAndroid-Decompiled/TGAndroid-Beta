package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends k11 {
    public final List R1;
    public final i55 S1;
    public suc T1;

    public p5(Context context, h8c h8cVar, i55 i55Var, List list) {
        super(context, null, false, false, 2, h8cVar);
        this.S1 = i55Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        this.n1.setTitle(F0());
        E();
        this.m1.setPadding(this.v0, cn.M(9.0f), this.v0, cn.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        this.m1.setOverScrollMode(2);
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.setOnClickListener(new j1(this, (byte) 2));
        f81Var.i(xo6.M0(2131747393, null), false, true);
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(f81Var, d);
        this.T1.O(false);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.K0);
        this.T1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return xo6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
