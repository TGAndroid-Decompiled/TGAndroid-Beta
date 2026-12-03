package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class oz1 extends cw1 {
    public boolean Qd;
    public final TLRPC.User Rd;
    public final TLRPC.User Sd;
    public final long Td;

    public oz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Rd = user;
        this.Sd = user2;
        this.Td = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Qd) {
            this.Qd = true;
            c41.b0(this).I(2131623990, qf6.a0(null, null, 2131751696, mhc.r(this.Rd)), pl.P2(qf6.a0(null, null, 2131751697, mhc.r(this.Sd)), -1, 0, new wt(this, this.Td, (byte) 6), null)).j();
        }
    }
}
