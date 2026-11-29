package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class lz1 extends zv1 {
    public boolean Md;
    public final TLRPC.User Nd;
    public final TLRPC.User Od;
    public final long Pd;

    public lz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Nd = user;
        this.Od = user2;
        this.Pd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Md) {
            this.Md = true;
            d41.b0(this).I(2131623990, nd6.a0(null, null, 2131751672, nec.r(this.Nd)), hm.N2(nd6.a0(null, null, 2131751673, nec.r(this.Od)), -1, 0, new ju(this, this.Pd, (byte) 6), null)).j();
        }
    }
}
