package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ca6 extends cw1 {
    public boolean Qd;
    public final TLRPC.User Rd;
    public final TLRPC.User[] Sd;
    public final long Td;

    public ca6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Rd = user;
        this.Sd = userArr;
        this.Td = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Qd) {
            this.Qd = true;
            c41.b0(this).I(2131623990, qf6.a0(null, null, 2131751696, mhc.r(this.Rd)), pl.P2(qf6.a0(null, null, 2131751697, mhc.r(this.Sd[0])), -1, 0, new wt(this, this.Td, (byte) 18), null)).j();
        }
    }
}
