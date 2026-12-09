package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ma1 extends nma {
    public final vy0 Q2;

    public ma1(Context context, String str, String str2, iwb iwbVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = vy0Var;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (wn6Var != null && wn6Var.m() == 1) {
            long j = ((TLRPC.Dialog) wn6Var.n(0)).id;
            if (j != 0 && j != njc.h(this.a).e()) {
                a0 = kh6.a0(null, null, 2131748922, xi7.s1(this.a).A1(j, true));
            } else {
                a0 = kh6.M0(2131748923, null);
            }
        } else {
            if (wn6Var == null) {
                m = 1;
            } else {
                m = wn6Var.m();
            }
            a0 = kh6.a0(null, null, 2131748925, kh6.G(m, "Chats", new Object[0]));
        }
        e41 Q = new m41(this.Q2.E, this.H0).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.j();
    }
}
