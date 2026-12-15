package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class aw0 extends gw1 {
    public boolean Yd;
    public final TLRPC.User Zd;
    public final long ae;
    public final zw0 be;

    public aw0(zw0 zw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.be = zw0Var;
        this.Zd = user;
        this.ae = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Yd) {
            this.Yd = true;
            m41.b0(this).I(2131623990, ki6.a0(null, null, 2131751698, wlc.r(this.Zd)), bm.Q2(ki6.a0(null, null, 2131751699, wlc.r(this.be.V)), -1, 0, new hu(this, this.ae, (byte) 3), null)).j();
        }
    }
}
