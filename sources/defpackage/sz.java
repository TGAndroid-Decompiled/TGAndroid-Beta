package defpackage;

import android.view.View;
public final class sz implements View.OnClickListener {
    public final byte a;
    public final e00 b;

    public sz(e00 e00Var, byte b) {
        this.a = b;
        this.b = e00Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        e00 e00Var = this.b;
        switch (b) {
            case 0:
                e00Var.dismiss();
                return;
            case 1:
                int value = e00Var.T1.getValue();
                int e = (int) e00Var.c2.e();
                if (value < e) {
                    bm.C3(e00Var.R1);
                    o40.w(ki6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new m41(e00Var.c, e00Var.H0), 2131624069, 36);
                    return;
                }
                e00Var.W0(value);
                return;
            default:
                e00Var.T1.setValueAnimated((int) e00Var.c2.e());
                return;
        }
    }
}
