package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class pv0 extends bw1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final long Pd;
    public final ow0 Qd;

    public pv0(ow0 ow0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Qd = ow0Var;
        this.Od = user;
        this.Pd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            b41.b0(this).I(2131623990, pf6.a0(null, null, 2131751696, mhc.r(this.Od)), ol.O2(pf6.a0(null, null, 2131751697, mhc.r(this.Qd.V)), -1, 0, new vt(this, this.Pd, (byte) 3), null)).j();
        }
    }
}
