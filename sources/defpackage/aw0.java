package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class aw0 extends kw1 {
    public boolean Vd;
    public final TLRPC.User Wd;
    public final long Xd;
    public final zw0 Yd;

    public aw0(zw0 zw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Yd = zw0Var;
        this.Wd = user;
        this.Xd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd) {
            this.Vd = true;
            m41.b0(this).I(2131623990, kh6.a0(null, null, 2131751697, bkc.r(this.Wd)), bm.Q2(kh6.a0(null, null, 2131751698, bkc.r(this.Yd.V)), -1, 0, new gu(this, this.Xd, (byte) 3), null)).j();
        }
    }
}
