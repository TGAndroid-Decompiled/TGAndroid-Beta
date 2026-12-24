package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ma1 extends tpa {
    public final ry0 Q2;

    public ma1(Context context, String str, String str2, k0c k0cVar, ry0 ry0Var) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = ry0Var;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (kp6Var != null && kp6Var.m() == 1) {
            long j = ((TLRPC.Dialog) kp6Var.n(0)).id;
            if (j != 0 && j != znc.h(this.a).e()) {
                a0 = wi6.a0(null, null, 2131748856, pk7.u1(this.a).C1(j, true));
            } else {
                a0 = wi6.M0(2131748857, null);
            }
        } else {
            if (kp6Var == null) {
                m = 1;
            } else {
                m = kp6Var.m();
            }
            a0 = wi6.a0(null, null, 2131748859, wi6.G(m, "Chats", new Object[0]));
        }
        b41 Q = new j41(this.Q2.E, this.H0).Q(2131624029, 36, bm.W2(a0));
        Q.s = false;
        Q.j();
    }
}
