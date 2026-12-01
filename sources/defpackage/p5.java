package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends zy0 {
    public final List O1;
    public final yx4 P1;
    public qec Q1;

    public p5(Context context, atb atbVar, yx4 yx4Var, List list) {
        super(context, null, false, false, 2, atbVar);
        this.P1 = yx4Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        this.k1.setTitle(E0());
        G();
        this.j1.setPadding(this.s0, gl.M(9.0f), this.s0, gl.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        o51 o51Var = new o51(atbVar, context, true);
        o51Var.setOnClickListener(new k1(this, (byte) 2));
        o51Var.i(ue6.M0(2131747548, null), false, true);
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(o51Var, d);
        this.Q1.O(false);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return ue6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
