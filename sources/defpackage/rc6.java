package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class rc6 extends gw1 {
    public boolean Yd;
    public final TLRPC.User Zd;
    public final TLRPC.User[] ae;
    public final long be;

    public rc6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Zd = user;
        this.ae = userArr;
        this.be = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Yd) {
            this.Yd = true;
            m41.b0(this).I(2131623990, fi6.a0(null, null, 2131751698, klc.r(this.Zd)), bm.Q2(fi6.a0(null, null, 2131751699, klc.r(this.ae[0])), -1, 0, new hu(this, this.be, (byte) 18), null)).j();
        }
    }
}
