package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class da1 extends dha {
    public final my0 U2;

    public da1(Context context, String str, String str2, wqb wqbVar, my0 my0Var) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = my0Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (zj6Var != null && zj6Var.m() == 1) {
            long j = ((TLRPC.Dialog) zj6Var.n(0)).id;
            if (j != 0 && j != aec.h(this.a).e()) {
                a0 = nd6.a0(null, null, 2131748906, ye7.t1(this.a).B1(j, true));
            } else {
                a0 = nd6.M0(2131748907, null);
            }
        } else {
            if (zj6Var == null) {
                m = 1;
            } else {
                m = zj6Var.m();
            }
            a0 = nd6.a0(null, null, 2131748909, nd6.G(m, "Chats", new Object[0]));
        }
        v31 Q = new d41(this.U2.F, this.J0).Q(2131624029, 36, hm.S2(a0));
        Q.s = false;
        Q.j();
    }
}
