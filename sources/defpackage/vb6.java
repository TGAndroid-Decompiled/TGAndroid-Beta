package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class vb6 extends hw1 {
    public boolean Zd;
    public final TLRPC.User ae;
    public final TLRPC.User[] be;
    public final long ce;

    public vb6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.ae = user;
        this.be = userArr;
        this.ce = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Zd) {
            this.Zd = true;
            m41.b0(this).I(2131623990, jh6.a0(null, null, 2131751698, rjc.r(this.ae)), am.Q2(jh6.a0(null, null, 2131751699, rjc.r(this.be[0])), -1, 0, new gu(this, this.ce, (byte) 18), null)).j();
        }
    }
}
