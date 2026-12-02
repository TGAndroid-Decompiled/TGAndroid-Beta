package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class nz1 extends bw1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final TLRPC.User Pd;
    public final long Qd;

    public nz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Od = user;
        this.Pd = user2;
        this.Qd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            b41.b0(this).I(2131623990, pf6.a0(null, null, 2131751696, mhc.r(this.Od)), ol.O2(pf6.a0(null, null, 2131751697, mhc.r(this.Pd)), -1, 0, new vt(this, this.Qd, (byte) 6), null)).j();
        }
    }
}
