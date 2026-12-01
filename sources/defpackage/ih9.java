package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class ih9 extends ov1 {
    public boolean Nd;
    public final TL_stars.TL_starGiftUnique Od;
    public final long Pd;

    public ih9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
            h31 O = p31.b0(this).O(this.Od.getDocument(), ve6.M0(2131752858, null), ve6.a0(null, null, 2131752859, bh3.r(this.currentAccount, this.Pd)));
            O.s = false;
            O.j();
            sl4 sl4Var = this.L9;
            if (sl4Var != null) {
                sl4Var.c(true);
            }
        }
    }
}
