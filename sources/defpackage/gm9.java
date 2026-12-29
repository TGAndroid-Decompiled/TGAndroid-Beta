package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class gm9 extends yv1 {
    public boolean je;
    public final TL_stars.TL_starGiftUnique ke;
    public final long le;

    public gm9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
            o41 O = v41.b0(this).O(this.ke.getDocument(), fj6.M0(2131752828, null), fj6.a0(null, null, 2131752829, gj3.r(this.currentAccount, this.le)));
            O.s = false;
            O.j();
            mo4 mo4Var = this.S9;
            if (mo4Var != null) {
                mo4Var.c(true);
            }
        }
    }
}
