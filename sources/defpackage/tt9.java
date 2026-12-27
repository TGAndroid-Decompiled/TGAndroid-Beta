package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class tt9 extends rx1 {
    public boolean je;
    public final TL_stars.TL_starGiftUnique ke;
    public final long le;

    public tt9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ke = tL_starGiftUnique;
        this.le = j;
        this.je = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            q51 O = x51.b0(this).O(this.ke.getDocument(), qo6.M0(2131752828, null), qo6.a0(null, null, 2131752829, dm3.r(this.currentAccount, this.le)));
            O.s = false;
            O.j();
            hs4 hs4Var = this.S9;
            if (hs4Var != null) {
                hs4Var.c(true);
            }
        }
    }
}
