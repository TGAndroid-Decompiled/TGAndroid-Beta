package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class nx0 extends yx1 {
    public boolean ie;
    public final TLRPC.User je;
    public final long ke;
    public final my0 le;

    public nx0(my0 my0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.le = my0Var;
        this.je = user;
        this.ke = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ie) {
            this.ie = true;
            d61.b0(this).I(2131623990, xo6.a0(null, null, 2131751662, uwc.r(this.je)), cn.R2(xo6.a0(null, null, 2131751663, uwc.r(this.le.b0)), -1, 0, new jv(this, this.ke, (byte) 3), null)).j();
        }
    }
}
