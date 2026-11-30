package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ru0 extends cv1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final long Pd;
    public final rv0 Qd;

    public ru0(rv0 rv0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Qd = rv0Var;
        this.Od = user;
        this.Pd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            e31.b0(this).I(2131623990, xd6.a0(null, null, 2131751696, jfc.r(this.Od)), hl.O2(xd6.a0(null, null, 2131751697, jfc.r(this.Qd.V)), -1, 0, new jt(this, this.Pd, (byte) 3), null)).j();
        }
    }
}
