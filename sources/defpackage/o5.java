package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class o5 extends d01 {
    public final List R1;
    public final d15 S1;
    public f8f T1;

    public o5(Context context, ule uleVar, d15 d15Var, List list) {
        super(context, null, false, false, 2, uleVar);
        this.S1 = d15Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.n1.setTitle(F0());
        D();
        this.m1.setPadding(this.v0, nm.M(9.0f), this.v0, nm.M(64.0f));
        this.m1.setOnItemClickListener(new l5((byte) 0));
        this.m1.setOverScrollMode(2);
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setOnClickListener(new j1(this, (byte) 2));
        w61Var.i(fj6.M0(2131747363, null), false, true);
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(w61Var, d);
        this.T1.O(false);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 3), this.K0);
        this.T1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return fj6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
