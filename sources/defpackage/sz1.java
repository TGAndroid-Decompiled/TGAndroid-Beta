package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class sz1 extends gw1 {
    public boolean Vd;
    public final TLRPC.User Wd;
    public final TLRPC.User Xd;
    public final long Yd;

    public sz1(Bundle bundle, TLRPC.User user, TLRPC.User user2, long j) {
        super(bundle);
        this.Wd = user;
        this.Xd = user2;
        this.Yd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Vd) {
            this.Vd = true;
            h41.b0(this).I(2131623990, fg6.a0(null, null, 2131751697, ijc.r(this.Wd)), ul.P2(fg6.a0(null, null, 2131751698, ijc.r(this.Xd)), -1, 0, new bu(this, this.Yd, (byte) 6), null)).j();
        }
    }
}
