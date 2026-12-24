package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class lz1 extends zv1 {
    public boolean be;
    public final TLRPC.User ce;
    public final TLRPC.User de;
    public final long ee;

    public lz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.ce = user;
        this.de = user2;
        this.ee = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.be) {
            this.be = true;
            j41.b0(this).I(2131623990, wi6.a0(null, null, 2131751695, moc.r(this.ce)), bm.R2(wi6.a0(null, null, 2131751696, moc.r(this.de)), -1, 0, new hu(this, this.ee, (byte) 6), null)).j();
        }
    }
}
