package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class au9 extends yx1 {
    public boolean ie;
    public final TL_stars.TL_starGiftUnique je;
    public final long ke;

    public au9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.je = tL_starGiftUnique;
        this.ke = j;
        this.ie = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ie) {
            this.ie = true;
            w51 O = d61.b0(this).O(this.je.getDocument(), xo6.M0(2131752828, null), xo6.a0(null, null, 2131752829, km3.r(this.currentAccount, this.ke)));
            O.s = false;
            O.j();
            ps4 ps4Var = this.R9;
            if (ps4Var != null) {
                ps4Var.c(true);
            }
        }
    }
}
