package defpackage;

import android.view.View;
public final class nz implements View.OnClickListener {
    public final byte a;
    public final yz b;

    public nz(yz yzVar, byte b) {
        this.a = b;
        this.b = yzVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yz yzVar = this.b;
        switch (b) {
            case 0:
                yzVar.dismiss();
                return;
            case 1:
                int value = yzVar.T1.getValue();
                int e = (int) yzVar.c2.e();
                if (value < e) {
                    ul.B3(yzVar.R1);
                    f10.v(fg6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new h41(yzVar.c, yzVar.H0), 2131624069, 36);
                    return;
                }
                yzVar.W0(value);
                return;
            default:
                yzVar.T1.setValueAnimated((int) yzVar.c2.e());
                return;
        }
    }
}
