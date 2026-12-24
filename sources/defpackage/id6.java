package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class id6 extends zv1 {
    public boolean be;
    public final TLRPC.User ce;
    public final TLRPC.User[] de;
    public final long ee;

    public id6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.ce = user;
        this.de = userArr;
        this.ee = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.be) {
            this.be = true;
            j41.b0(this).I(2131623990, wi6.a0(null, null, 2131751695, moc.r(this.ce)), bm.R2(wi6.a0(null, null, 2131751696, moc.r(this.de[0])), -1, 0, new hu(this, this.ee, (byte) 19), null)).j();
        }
    }
}
