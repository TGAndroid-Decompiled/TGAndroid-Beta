package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class hf9 extends zv1 {
    public boolean Md;
    public final TL_stars.TL_starGiftUnique Nd;
    public final long Od;

    public hf9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Nd = tL_starGiftUnique;
        this.Od = j;
        this.Md = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Md) {
            this.Md = true;
            v31 O = d41.b0(this).O(this.Nd.getDocument(), nd6.M0(2131752834, null), nd6.a0(null, null, 2131752835, fh3.r(this.currentAccount, this.Od)));
            O.s = false;
            O.j();
            xk4 xk4Var = this.K9;
            if (xk4Var != null) {
                xk4Var.c(true);
            }
        }
    }
}
