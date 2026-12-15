package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class ml9 extends gw1 {
    public boolean Yd;
    public final TL_stars.TL_starGiftUnique Zd;
    public final long ae;

    public ml9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Zd = tL_starGiftUnique;
        this.ae = j;
        this.Yd = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Yd) {
            this.Yd = true;
            e41 O = m41.b0(this).O(this.Zd.getDocument(), ki6.M0(2131752860, null), ki6.a0(null, null, 2131752861, si3.r(this.currentAccount, this.ae)));
            O.s = false;
            O.j();
            rn4 rn4Var = this.L9;
            if (rn4Var != null) {
                rn4Var.c(true);
            }
        }
    }
}
