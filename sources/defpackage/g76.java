package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class g76 extends cv1 {
    public boolean Kd;
    public final TLRPC.User Ld;
    public final TLRPC.User[] Md;
    public final long Nd;

    public g76(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Ld = user;
        this.Md = userArr;
        this.Nd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Kd) {
            this.Kd = true;
            e31.b0(this).I(2131623990, sc6.a0(null, null, 2131751696, cec.r(this.Ld)), gl.O2(sc6.a0(null, null, 2131751697, cec.r(this.Md[0])), -1, 0, new jt(this, this.Nd, (byte) 18), null)).j();
        }
    }
}
