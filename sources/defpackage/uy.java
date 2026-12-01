package defpackage;

import android.view.View;
public final class uy implements View.OnClickListener {
    public final byte a;
    public final fz b;

    public uy(fz fzVar, byte b) {
        this.a = b;
        this.b = fzVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fz fzVar = this.b;
        switch (b) {
            case 0:
                fzVar.dismiss();
                return;
            case 1:
                int value = fzVar.T1.getValue();
                int e = (int) fzVar.c2.e();
                if (value < e) {
                    gl.A3(fzVar.R1);
                    m00.v(ve6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new p31(fzVar.c, fzVar.H0), 2131624068, 36);
                    return;
                }
                fzVar.W0(value);
                return;
            default:
                fzVar.T1.setValueAnimated((int) fzVar.c2.e());
                return;
        }
    }
}
