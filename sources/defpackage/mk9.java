package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class mk9 extends kw1 {
    public boolean Vd;
    public final TL_stars.TL_starGiftUnique Wd;
    public final long Xd;

    public mk9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
            e41 O = m41.b0(this).O(this.Wd.getDocument(), kh6.M0(2131752859, null), kh6.a0(null, null, 2131752860, gi3.r(this.currentAccount, this.Xd)));
            O.s = false;
            O.j();
            bn4 bn4Var = this.L9;
            if (bn4Var != null) {
                bn4Var.c(true);
            }
        }
    }
}
