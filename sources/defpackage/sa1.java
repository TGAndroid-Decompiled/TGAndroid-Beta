package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class sa1 extends rma {
    public final dz0 T2;

    public sa1(Context context, String str, String str2, wie wieVar, dz0 dz0Var) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = dz0Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (xo6Var != null && xo6Var.m() == 1) {
            long j = ((yxb) xo6Var.n(0)).id;
            if (j != 0 && j != b6f.h(this.a).e()) {
                a0 = ki6.a0(null, null, 2131748826, gj7.w1(this.a).E1(j, true));
            } else {
                a0 = ki6.M0(2131748827, null);
            }
        } else {
            if (xo6Var == null) {
                m = 1;
            } else {
                m = xo6Var.m();
            }
            a0 = ki6.a0(null, null, 2131748829, ki6.G(m, "Chats", new Object[0]));
        }
        n41 Q = new u41(this.T2.H, this.K0).Q(2131624029, 36, nm.X2(a0));
        Q.s = false;
        Q.j();
    }
}
