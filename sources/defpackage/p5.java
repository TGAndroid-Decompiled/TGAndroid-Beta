package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends k01 {
    public final List R1;
    public final e45 S1;
    public ksc T1;

    public p5(Context context, f6c f6cVar, e45 e45Var, List list) {
        super(context, null, false, false, 2, f6cVar);
        this.S1 = e45Var;
        this.R1 = list;
        this.t1 = 0.2f;
        this.E1 = false;
        this.D1 = cm.M(12.0f);
        this.n1.setTitle(E0());
        D();
        this.m1.setPadding(this.v0, cm.M(9.0f), this.v0, cm.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        this.m1.setOverScrollMode(2);
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.setOnClickListener(new j1(this, (byte) 2));
        f71Var.i(on6.M0(2131747437, null), false, true);
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(f71Var, d);
        this.T1.O(false);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.K0);
        this.T1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.R1;
        if (list == null) {
            return null;
        }
        return on6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
