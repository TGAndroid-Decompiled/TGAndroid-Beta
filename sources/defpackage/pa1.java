package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class pa1 extends qna {
    public final vy0 Q2;

    public pa1(Context context, String str, String str2, rxb rxbVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = vy0Var;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (ro6Var != null && ro6Var.m() == 1) {
            long j = ((TLRPC.Dialog) ro6Var.n(0)).id;
            if (j != 0 && j != wkc.h(this.a).e()) {
                a0 = fi6.a0(null, null, 2131748905, ij7.s1(this.a).A1(j, true));
            } else {
                a0 = fi6.M0(2131748906, null);
            }
        } else {
            if (ro6Var == null) {
                m = 1;
            } else {
                m = ro6Var.m();
            }
            a0 = fi6.a0(null, null, 2131748908, fi6.G(m, "Chats", new Object[0]));
        }
        e41 Q = new m41(this.Q2.E, this.H0).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.j();
    }
}
