package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class dv0 extends ov1 {
    public boolean Nd;
    public final TLRPC.User Od;
    public final long Pd;
    public final cw0 Qd;

    public dv0(cw0 cw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Qd = cw0Var;
        this.Od = user;
        this.Pd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Nd) {
            this.Nd = true;
            p31.b0(this).I(2131623990, ue6.a0(null, null, 2131751696, rgc.r(this.Od)), gl.O2(ue6.a0(null, null, 2131751697, rgc.r(this.Qd.V)), -1, 0, new ht(this, this.Pd, (byte) 3), null)).j();
        }
    }
}
