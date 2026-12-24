package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class kc6 extends tpa {
    public final oc6 Q2;

    public kc6(oc6 oc6Var, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = oc6Var;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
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
            a0 = wi6.a0(null, null, 2131748859, wi6.G(i, "Chats", new Object[0]));
        }
        this.Q2.f(bm.W2(a0));
    }
}
