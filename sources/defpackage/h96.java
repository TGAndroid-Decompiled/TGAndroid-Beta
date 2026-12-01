package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class h96 extends ov1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final TLRPC.User[] Pd;
    public final long Qd;

    public h96(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Od = user;
        this.Pd = userArr;
        this.Qd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            p31.b0(this).I(2131623990, ue6.a0(null, null, 2131751696, lgc.r(this.Od)), gl.O2(ue6.a0(null, null, 2131751697, lgc.r(this.Pd[0])), -1, 0, new ht(this, this.Qd, (byte) 18), null)).j();
        }
    }
}
