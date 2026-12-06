package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class pj9 extends gw1 {
    public boolean Vd;
    public final TL_stars.TL_starGiftUnique Wd;
    public final long Xd;

    public pj9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Wd = tL_starGiftUnique;
        this.Xd = j;
        this.Vd = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd) {
            this.Vd = true;
            z31 O = h41.b0(this).O(this.Wd.getDocument(), fg6.M0(2131752859, null), fg6.a0(null, null, 2131752860, ai3.r(this.currentAccount, this.Xd)));
            O.s = false;
            O.j();
            xm4 xm4Var = this.L9;
            if (xm4Var != null) {
                xm4Var.c(true);
            }
        }
    }
}
