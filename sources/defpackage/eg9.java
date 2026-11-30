package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class eg9 extends cv1 {
    public boolean Nd;
    public final TL_stars.TL_starGiftUnique Od;
    public final long Pd;

    public eg9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super(bundle);
        this.Od = tL_starGiftUnique;
        this.Pd = j;
        this.Nd = false;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            w21 O = e31.b0(this).O(this.Od.getDocument(), xd6.M0(2131752858, null), xd6.a0(null, null, 2131752859, ig3.r(this.currentAccount, this.Pd)));
            O.s = false;
            O.j();
            uk4 uk4Var = this.L9;
            if (uk4Var != null) {
                uk4Var.c(true);
            }
        }
    }
}
