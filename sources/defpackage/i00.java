package defpackage;

import android.view.View;
public final class i00 implements View.OnClickListener {
    public final byte a;
    public final t00 b;

    public i00(t00 t00Var, byte b) {
        this.a = b;
        this.b = t00Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t00 t00Var = this.b;
        switch (b) {
            case 0:
                t00Var.dismiss();
                return;
            case 1:
                int value = t00Var.W1.getValue();
                int e = (int) t00Var.f2.e();
                if (value < e) {
                    nm.E3(t00Var.U1);
                    h50.w(ki6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new u41(t00Var.c, t00Var.K0), 2131624084, 36);
                    return;
                }
                t00Var.X0(value);
                return;
            default:
                t00Var.W1.setValueAnimated((int) t00Var.f2.e());
                return;
        }
    }
}
