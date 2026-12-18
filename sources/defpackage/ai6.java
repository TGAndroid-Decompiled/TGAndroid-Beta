package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ai6 extends zw1 {
    public boolean ce;
    public final TLRPC.User de;
    public final TLRPC.User[] ee;
    public final long fe;

    public ai6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.de = user;
        this.ee = userArr;
        this.fe = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.ce) {
            this.ce = true;
            d51.b0(this).I(2131623990, on6.a0(null, null, 2131751698, muc.r(this.de)), cm.Q2(on6.a0(null, null, 2131751699, muc.r(this.ee[0])), -1, 0, new ju(this, this.fe, (byte) 19), null)).j();
        }
    }
}
