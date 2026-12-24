package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class gn9 extends zv1 {
    public boolean be;
    public final TL_stars.TL_starGiftUnique ce;
    public final long de;

    public gn9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ce = tL_starGiftUnique;
        this.de = j;
        this.be = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.be) {
            this.be = true;
            b41 O = j41.b0(this).O(this.ce.getDocument(), wi6.M0(2131752860, null), wi6.a0(null, null, 2131752861, qi3.r(this.currentAccount, this.de)));
            O.s = false;
            O.j();
            on4 on4Var = this.N9;
            if (on4Var != null) {
                on4Var.c(true);
            }
        }
    }
}
