package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class rv0 extends zv1 {
    public boolean Md;
    public final TLRPC.User Nd;
    public final long Od;
    public final qw0 Pd;

    public rv0(qw0 qw0Var, Bundle bundle, TLRPC.User user, long j) {
        super(bundle);
        this.Pd = qw0Var;
        this.Nd = user;
        this.Od = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Md) {
            this.Md = true;
            d41.b0(this).I(2131623990, nd6.a0(null, null, 2131751672, nec.r(this.Nd)), hm.N2(nd6.a0(null, null, 2131751673, nec.r(this.Pd.V)), -1, 0, new ju(this, this.Od, (byte) 3), null)).j();
        }
    }
}
