package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class j86 extends cv1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final TLRPC.User[] Pd;
    public final long Qd;

    public j86(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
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
            e31.b0(this).I(2131623990, xd6.a0(null, null, 2131751696, jfc.r(this.Od)), hl.O2(xd6.a0(null, null, 2131751697, jfc.r(this.Pd[0])), -1, 0, new jt(this, this.Qd, (byte) 18), null)).j();
        }
    }
}
