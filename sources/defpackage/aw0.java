package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class aw0 extends hw1 {
    public boolean Zd;
    public final TLRPC.User ae;
    public final long be;
    public final zw0 ce;

    public aw0(zw0 zw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.ce = zw0Var;
        this.ae = user;
        this.be = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Zd) {
            this.Zd = true;
            m41.b0(this).I(2131623990, jh6.a0(null, null, 2131751698, rjc.r(this.ae)), am.Q2(jh6.a0(null, null, 2131751699, rjc.r(this.ce.V)), -1, 0, new gu(this, this.be, (byte) 3), null)).j();
        }
    }
}
