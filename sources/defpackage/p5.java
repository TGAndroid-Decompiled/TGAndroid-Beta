package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends wz0 {
    public final List O1;
    public final kz4 P1;
    public rhc Q1;

    public p5(Context context, ewb ewbVar, kz4 kz4Var, List list) {
        super(context, null, false, false, 2, ewbVar);
        this.P1 = kz4Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = am.M(12.0f);
        this.k1.setTitle(E0());
        F();
        this.j1.setPadding(this.s0, am.M(9.0f), this.s0, am.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.setOnClickListener(new k1(this, (byte) 2));
        l61Var.i(jh6.M0(2131747489, null), false, true);
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(l61Var, d);
        this.Q1.O(false);
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return jh6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
