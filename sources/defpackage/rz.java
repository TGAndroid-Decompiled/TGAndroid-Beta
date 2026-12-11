package defpackage;

import android.view.View;
public final class rz implements View.OnClickListener {
    public final byte a;
    public final d00 b;

    public rz(d00 d00Var, byte b) {
        this.a = b;
        this.b = d00Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d00 d00Var = this.b;
        switch (b) {
            case 0:
                d00Var.dismiss();
                return;
            case 1:
                int value = d00Var.T1.getValue();
                int e = (int) d00Var.c2.e();
                if (value < e) {
                    am.C3(d00Var.R1);
                    j10.v(jh6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new m41(d00Var.c, d00Var.H0), 2131624069, 36);
                    return;
                }
                d00Var.W0(value);
                return;
            default:
                d00Var.T1.setValueAnimated((int) d00Var.c2.e());
                return;
        }
    }
}
