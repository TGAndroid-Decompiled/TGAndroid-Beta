package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class qv0 extends cw1 {
    public boolean Qd;
    public final TLRPC.User Rd;
    public final long Sd;
    public final pw0 Td;

    public qv0(pw0 pw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Td = pw0Var;
        this.Rd = user;
        this.Sd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Qd) {
            this.Qd = true;
            c41.b0(this).I(2131623990, qf6.a0(null, null, 2131751696, mhc.r(this.Rd)), pl.P2(qf6.a0(null, null, 2131751697, mhc.r(this.Td.V)), -1, 0, new wt(this, this.Sd, (byte) 3), null)).j();
        }
    }
}
