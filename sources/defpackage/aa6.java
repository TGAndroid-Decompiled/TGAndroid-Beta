package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class aa6 extends bw1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final TLRPC.User[] Pd;
    public final long Qd;

    public aa6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Od = user;
        this.Pd = userArr;
        this.Qd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            b41.b0(this).I(2131623990, of6.a0(null, null, 2131751696, lhc.r(this.Od)), ol.O2(of6.a0(null, null, 2131751697, lhc.r(this.Pd[0])), -1, 0, new vt(this, this.Qd, (byte) 18), null)).j();
        }
    }
}
