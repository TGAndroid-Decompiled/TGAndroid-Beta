package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class jj6 extends yx1 {
    public boolean ie;
    public final TLRPC.User je;
    public final TLRPC.User[] ke;
    public final long le;

    public jj6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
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
            d61.b0(this).I(2131623990, xo6.a0(null, null, 2131751662, uwc.r(this.je)), cn.R2(xo6.a0(null, null, 2131751663, uwc.r(this.ke[0])), -1, 0, new jv(this, this.le, (byte) 19), null)).j();
        }
    }
}
