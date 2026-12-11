package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class sz1 extends hw1 {
    public boolean Zd;
    public final TLRPC.User ae;
    public final TLRPC.User be;
    public final long ce;

    public sz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.ae = user;
        this.be = user2;
        this.ce = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Zd) {
            this.Zd = true;
            m41.b0(this).I(2131623990, jh6.a0(null, null, 2131751698, rjc.r(this.ae)), am.Q2(jh6.a0(null, null, 2131751699, rjc.r(this.be)), -1, 0, new gu(this, this.ce, (byte) 6), null)).j();
        }
    }
}
