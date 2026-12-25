package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class hj6 extends wx1 {
    public boolean ie;
    public final TLRPC.User je;
    public final TLRPC.User[] ke;
    public final long le;

    public hj6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.je = user;
        this.ke = userArr;
        this.le = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ie) {
            this.ie = true;
            b61.b0(this).I(2131623990, uo6.a0(null, null, 2131751662, lvc.r(this.je)), cn.R2(uo6.a0(null, null, 2131751663, lvc.r(this.ke[0])), -1, 0, new jv(this, this.le, (byte) 19), null)).j();
        }
    }
}
