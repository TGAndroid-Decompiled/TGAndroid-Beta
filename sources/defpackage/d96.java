package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class d96 extends zja {
    public final h96 Q2;

    public d96(h96 h96Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = h96Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (bm6Var != null && bm6Var.m() == 1) {
            long j = ((TLRPC.Dialog) bm6Var.n(0)).id;
            if (j != 0 && j != ygc.h(this.a).e()) {
                a0 = qf6.a0(null, null, 2131748930, ah7.s1(this.a).A1(j, true));
            } else {
                a0 = qf6.M0(2131748931, null);
            }
        } else {
            a0 = qf6.a0(null, null, 2131748933, qf6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(pl.U2(a0));
    }
}
