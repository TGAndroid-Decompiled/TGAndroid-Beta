package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.tl.TL_stars;
public final class ej9 extends bw1 {
    public boolean Vd;
    public final TL_stars.TL_starGiftUnique Wd;
    public final long Xd;

    public ej9(Bundle bundle, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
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
            u31 O = c41.b0(this).O(this.Wd.getDocument(), ag6.M0(2131752858, null), ag6.a0(null, null, 2131752859, uh3.r(this.currentAccount, this.Xd)));
            O.s = false;
            O.j();
            vm4 vm4Var = this.L9;
            if (vm4Var != null) {
                vm4Var.c(true);
            }
        }
    }
}
