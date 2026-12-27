package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ix0 extends rx1 {
    public boolean je;
    public final TLRPC.User ke;
    public final long le;
    public final hy0 me;

    public ix0(hy0 hy0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.me = hy0Var;
        this.ke = user;
        this.le = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            x51.b0(this).I(2131623990, qo6.a0(null, null, 2131751662, zfe.r(this.ke)), an.S2(qo6.a0(null, null, 2131751663, zfe.r(this.me.b0)), -1, 0, new hv(this, this.le, (byte) 3), null)).j();
        }
    }
}
