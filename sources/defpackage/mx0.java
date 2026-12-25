package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class mx0 extends wx1 {
    public boolean ie;
    public final TLRPC.User je;
    public final long ke;
    public final ly0 le;

    public mx0(ly0 ly0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.le = ly0Var;
        this.je = user;
        this.ke = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ie) {
            this.ie = true;
            b61.b0(this).I(2131623990, uo6.a0(null, null, 2131751662, lvc.r(this.je)), cn.R2(uo6.a0(null, null, 2131751663, lvc.r(this.le.b0)), -1, 0, new jv(this, this.ke, (byte) 3), null)).j();
        }
    }
}
