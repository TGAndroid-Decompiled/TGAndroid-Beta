package defpackage;

import android.view.View;
public final class hz implements View.OnClickListener {
    public final byte a;
    public final sz b;

    public hz(sz szVar, byte b) {
        this.a = b;
        this.b = szVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sz szVar = this.b;
        switch (b) {
            case 0:
                szVar.dismiss();
                return;
            case 1:
                int value = szVar.T1.getValue();
                int e = (int) szVar.c2.e();
                if (value < e) {
                    ol.A3(szVar.R1);
                    z00.v(pf6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new b41(szVar.c, szVar.H0), 2131624068, 36);
                    return;
                }
                szVar.W0(value);
                return;
            default:
                szVar.T1.setValueAnimated((int) szVar.c2.e());
                return;
        }
    }
}
