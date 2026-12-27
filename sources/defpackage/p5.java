package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends e11 {
    public final List R1;
    public final d55 S1;
    public wde T1;

    public p5(Context context, krd krdVar, d55 d55Var, List list) {
        super(context, null, false, false, 2, krdVar);
        this.S1 = d55Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.n1.setTitle(F0());
        D();
        this.m1.setPadding(this.v0, an.M(9.0f), this.v0, an.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        this.m1.setOverScrollMode(2);
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.setOnClickListener(new j1(this, (byte) 2));
        z71Var.i(qo6.M0(2131747396, null), false, true);
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(z71Var, d);
        this.T1.O(false);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 3), this.K0);
        this.T1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return qo6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
