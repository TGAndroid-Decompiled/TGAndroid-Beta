package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ow0 extends zw1 {
    public boolean ce;
    public final TLRPC.User de;
    public final long ee;
    public final nx0 fe;

    public ow0(nx0 nx0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.fe = nx0Var;
        this.de = user;
        this.ee = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ce) {
            this.ce = true;
            d51.b0(this).I(2131623990, on6.a0(null, null, 2131751698, muc.r(this.de)), cm.Q2(on6.a0(null, null, 2131751699, muc.r(this.fe.b0)), -1, 0, new ju(this, this.ee, (byte) 3), null)).j();
        }
    }
}
