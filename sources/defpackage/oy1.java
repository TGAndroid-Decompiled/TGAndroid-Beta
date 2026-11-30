package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class oy1 extends cv1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final TLRPC.User Pd;
    public final long Qd;

    public oy1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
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
            e31.b0(this).I(2131623990, xd6.a0(null, null, 2131751696, jfc.r(this.Od)), hl.O2(xd6.a0(null, null, 2131751697, jfc.r(this.Pd)), -1, 0, new jt(this, this.Qd, (byte) 6), null)).j();
        }
    }
}
