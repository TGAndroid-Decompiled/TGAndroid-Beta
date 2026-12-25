package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class dc1 extends jwa {
    public final h01 T2;

    public dc1(Context context, String str, String str2, z6c z6cVar, h01 h01Var) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = h01Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (jv6Var != null && jv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) jv6Var.n(0)).id;
            if (j != 0 && j != yuc.h(this.a).e()) {
                a0 = uo6.a0(null, null, 2131748826, cq7.w1(this.a).E1(j, true));
            } else {
                a0 = uo6.M0(2131748827, null);
            }
        } else {
            if (jv6Var == null) {
                m = 1;
            } else {
                m = jv6Var.m();
            }
            a0 = uo6.a0(null, null, 2131748829, uo6.G(m, "Chats", new Object[0]));
        }
        u51 Q = new b61(this.T2.H, this.K0).Q(2131624029, 36, cn.W2(a0));
        Q.s = false;
        Q.j();
    }
}
