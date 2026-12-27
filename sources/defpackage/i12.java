package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class i12 extends rx1 {
    public boolean je;
    public final TLRPC.User ke;
    public final TLRPC.User le;
    public final long me;

    public i12(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.ke = user;
        this.le = user2;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            x51.b0(this).I(2131623990, qo6.a0(null, null, 2131751662, zfe.r(this.ke)), an.S2(qo6.a0(null, null, 2131751663, zfe.r(this.le)), -1, 0, new hv(this, this.me, (byte) 6), null)).j();
        }
    }
}
