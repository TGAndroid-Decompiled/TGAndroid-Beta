package defpackage;

import android.view.View;
public final class iz implements View.OnClickListener {
    public final byte a;
    public final tz b;

    public iz(tz tzVar, byte b) {
        this.a = b;
        this.b = tzVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tz tzVar = this.b;
        switch (b) {
            case 0:
                tzVar.dismiss();
                return;
            case 1:
                int value = tzVar.T1.getValue();
                int e = (int) tzVar.c2.e();
                if (value < e) {
                    pl.B3(tzVar.R1);
                    a10.v(ag6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new c41(tzVar.c, tzVar.H0), 2131624068, 36);
                    return;
                }
                tzVar.W0(value);
                return;
            default:
                tzVar.T1.setValueAnimated((int) tzVar.c2.e());
                return;
        }
    }
}
