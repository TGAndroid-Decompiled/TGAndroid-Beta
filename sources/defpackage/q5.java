package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class q5 extends sz0 {
    public final List R1;
    public final ny4 S1;
    public kgf T1;

    public q5(Context context, wue wueVar, ny4 ny4Var, List list) {
        super(context, null, false, false, 2, wueVar);
        this.S1 = ny4Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.n1.setTitle(E0());
        D();
        this.m1.setPadding(this.v0, pm.M(9.0f), this.v0, pm.M(64.0f));
        this.m1.setOnItemClickListener(new n5((byte) 0));
        this.m1.setOverScrollMode(2);
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setOnClickListener(new j1(this, (byte) 2));
        k61Var.i(rf6.M0(2131747363, null), false, true);
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(k61Var, d);
        this.T1.O(false);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 3), this.K0);
        this.T1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return rf6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
