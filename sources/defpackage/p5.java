package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.List;
public final class p5 extends zy0 {
    public final List O1;
    public final zx4 P1;
    public oec Q1;

    public p5(Context context, ysb ysbVar, zx4 zx4Var, List list) {
        super(context, null, false, false, 2, ysbVar);
        this.P1 = zx4Var;
        this.O1 = list;
        this.q1 = 0.2f;
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        this.k1.setTitle(E0());
        G();
        this.j1.setPadding(this.s0, gl.M(9.0f), this.s0, gl.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        this.j1.setOverScrollMode(2);
        o51 o51Var = new o51(ysbVar, context, true);
        o51Var.setOnClickListener(new k1(this, (byte) 2));
        o51Var.i(ve6.M0(2131747550, null), false, true);
        FrameLayout.LayoutParams d = uxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(o51Var, d);
        this.Q1.O(false);
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 3), this.H0);
        this.Q1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        List list = this.O1;
        if (list == null) {
            return null;
        }
        return ve6.G(list.size(), "Gift2AuctionsAcquiredGifts", new Object[0]);
    }
}
