package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends lz0 {
    public final List O1;
    public final sy4 P1;
    public kfc Q1;

    public p5(Context context, rtb rtbVar, sy4 sy4Var, List list) {
        super(context, null, false, false, 2, rtbVar);
        this.P1 = sy4Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        this.k1.setTitle(E0());
        F();
        this.j1.setPadding(this.s0, ol.M(9.0f), this.s0, ol.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        a61 a61Var = new a61(rtbVar, context, true);
        a61Var.setOnClickListener(new k1(this, (byte) 2));
        a61Var.i(of6.M0(2131747545, null), false, true);
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(a61Var, d);
        this.Q1.O(false);
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return of6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
