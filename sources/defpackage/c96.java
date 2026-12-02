package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class c96 extends zja {
    public final g96 Q2;

    public c96(g96 g96Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = g96Var;
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (am6Var != null && am6Var.m() == 1) {
            long j = ((TLRPC.Dialog) am6Var.n(0)).id;
            if (j != 0 && j != ygc.h(this.a).e()) {
                a0 = pf6.a0(null, null, 2131748930, zg7.s1(this.a).A1(j, true));
            } else {
                a0 = pf6.M0(2131748931, null);
            }
        } else {
            a0 = pf6.a0(null, null, 2131748933, pf6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(ol.T2(a0));
    }
}
