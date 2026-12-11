package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class ek9 extends hw1 {
    public boolean Zd;
    public final TL_stars.TL_starGiftUnique ae;
    public final long be;

    public ek9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.ae = tL_starGiftUnique;
        this.be = j;
        this.Zd = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Zd) {
            this.Zd = true;
            e41 O = m41.b0(this).O(this.ae.getDocument(), jh6.M0(2131752860, null), jh6.a0(null, null, 2131752861, fi3.r(this.currentAccount, this.be)));
            O.s = false;
            O.j();
            an4 an4Var = this.L9;
            if (an4Var != null) {
                an4Var.c(true);
            }
        }
    }
}
