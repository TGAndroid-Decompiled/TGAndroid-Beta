package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ji6 extends jwa {
    public final ni6 T2;

    public ji6(ni6 ni6Var, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = ni6Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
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
            a0 = uo6.a0(null, null, 2131748829, uo6.G(i, "Chats", new Object[0]));
        }
        this.T2.f(cn.W2(a0));
    }
}
