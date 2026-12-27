package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class dj6 extends rx1 {
    public boolean je;
    public final TLRPC.User ke;
    public final TLRPC.User[] le;
    public final long me;

    public dj6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.ke = user;
        this.le = userArr;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.je) {
            this.je = true;
            x51.b0(this).I(2131623990, qo6.a0(null, null, 2131751662, zfe.r(this.ke)), an.S2(qo6.a0(null, null, 2131751663, zfe.r(this.le[0])), -1, 0, new hv(this, this.me, (byte) 18), null)).j();
        }
    }
}
