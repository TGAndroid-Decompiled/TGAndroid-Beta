package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ca1 extends zja {
    public final ly0 Q2;

    public ca1(Context context, String str, String str2, stb stbVar, ly0 ly0Var) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = ly0Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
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
            if (bm6Var == null) {
                m = 1;
            } else {
                m = bm6Var.m();
            }
            a0 = qf6.a0(null, null, 2131748933, qf6.G(m, "Chats", new Object[0]));
        }
        u31 Q = new c41(this.Q2.E, this.H0).Q(2131624029, 36, pl.U2(a0));
        Q.s = false;
        Q.j();
    }
}
