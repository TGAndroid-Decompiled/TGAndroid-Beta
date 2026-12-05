package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class qv0 extends bw1 {
    public boolean Vd;
    public final TLRPC.User Wd;
    public final long Xd;
    public final pw0 Yd;

    public qv0(pw0 pw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Yd = pw0Var;
        this.Wd = user;
        this.Xd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd) {
            this.Vd = true;
            c41.b0(this).I(2131623990, ag6.a0(null, null, 2131751696, bjc.r(this.Wd)), pl.P2(ag6.a0(null, null, 2131751697, bjc.r(this.Yd.V)), -1, 0, new wt(this, this.Xd, (byte) 3), null)).j();
        }
    }
}
