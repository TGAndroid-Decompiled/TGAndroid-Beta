package defpackage;

import android.view.View;
public final class tz implements View.OnClickListener {
    public final byte a;
    public final f00 b;

    public tz(f00 f00Var, byte b) {
        this.a = b;
        this.b = f00Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        f00 f00Var = this.b;
        switch (b) {
            case 0:
                f00Var.dismiss();
                return;
            case 1:
                int value = f00Var.T1.getValue();
                int e = (int) f00Var.c2.e();
                if (value < e) {
                    bm.D3(f00Var.R1);
                    o40.w(wi6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new j41(f00Var.c, f00Var.H0), 2131624070, 36);
                    return;
                }
                f00Var.X0(value);
                return;
            default:
                f00Var.T1.setValueAnimated((int) f00Var.c2.e());
                return;
        }
    }
}
