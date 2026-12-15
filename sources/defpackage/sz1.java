package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class sz1 extends gw1 {
    public boolean Yd;
    public final TLRPC.User Zd;
    public final TLRPC.User ae;
    public final long be;

    public sz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Zd = user;
        this.ae = user2;
        this.be = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Yd) {
            this.Yd = true;
            m41.b0(this).I(2131623990, hi6.a0(null, null, 2131751698, rlc.r(this.Zd)), bm.Q2(hi6.a0(null, null, 2131751699, rlc.r(this.ae)), -1, 0, new hu(this, this.be, (byte) 6), null)).j();
        }
    }
}
