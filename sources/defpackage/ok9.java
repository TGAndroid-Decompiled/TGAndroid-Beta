package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class ok9 extends yv1 {
    public boolean je;
    public final TL_stars.TL_starGiftUnique ke;
    public final long le;

    public ok9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
            n41 O = u41.b0(this).O(this.ke.getDocument(), ki6.M0(2131752828, null), ki6.a0(null, null, 2131752829, fj3.r(this.currentAccount, this.le)));
            O.s = false;
            O.j();
            lo4 lo4Var = this.S9;
            if (lo4Var != null) {
                lo4Var.c(true);
            }
        }
    }
}
