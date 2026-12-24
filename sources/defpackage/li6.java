package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class li6 extends jxa {
    public final pi6 T2;

    public li6(pi6 pi6Var, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = pi6Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (mv6Var != null && mv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) mv6Var.n(0)).id;
            if (j != 0 && j != hwc.h(this.a).e()) {
                a0 = xo6.a0(null, null, 2131748823, pq7.v1(this.a).D1(j, true));
            } else {
                a0 = xo6.M0(2131748824, null);
            }
        } else {
            a0 = xo6.a0(null, null, 2131748826, xo6.G(i, "Chats", new Object[0]));
        }
        this.T2.f(cn.W2(a0));
    }
}
