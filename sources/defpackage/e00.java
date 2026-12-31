package defpackage;

import android.view.View;
public final class e00 implements View.OnClickListener {
    public final byte a;
    public final p00 b;

    public e00(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                p00Var.dismiss();
                return;
            case 1:
                int value = p00Var.W1.getValue();
                int e = (int) p00Var.f2.e();
                if (value < e) {
                    pm.E3(p00Var.U1);
                    c50.w(rf6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new j41(p00Var.c, p00Var.K0), 2131624084, 36);
                    return;
                }
                p00Var.X0(value);
                return;
            default:
                p00Var.W1.setValueAnimated((int) p00Var.f2.e());
                return;
        }
    }
}
