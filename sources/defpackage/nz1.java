package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class nz1 extends bw1 {
    public boolean Vd;
    public final TLRPC.User Wd;
    public final TLRPC.User Xd;
    public final long Yd;

    public nz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Wd = user;
        this.Xd = user2;
        this.Yd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd) {
            this.Vd = true;
            c41.b0(this).I(2131623990, ag6.a0(null, null, 2131751696, bjc.r(this.Wd)), pl.P2(ag6.a0(null, null, 2131751697, bjc.r(this.Xd)), -1, 0, new wt(this, this.Yd, (byte) 6), null)).j();
        }
    }
}
