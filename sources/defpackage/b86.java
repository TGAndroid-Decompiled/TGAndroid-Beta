package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class b86 extends zv1 {
    public boolean Md;
    public final TLRPC.User Nd;
    public final TLRPC.User[] Od;
    public final long Pd;

    public b86(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.Nd = user;
        this.Od = userArr;
        this.Pd = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (!this.Md) {
            this.Md = true;
            d41.b0(this).I(2131623990, nd6.a0(null, null, 2131751672, nec.r(this.Nd)), hm.N2(nd6.a0(null, null, 2131751673, nec.r(this.Od[0])), -1, 0, new ju(this, this.Pd, (byte) 18), null)).j();
        }
    }
}
