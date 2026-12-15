package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class vb6 extends tna {
    public final zb6 Q2;

    public vb6(zb6 zb6Var, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = zb6Var;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (to6Var != null && to6Var.m() == 1) {
            long j = ((TLRPC.Dialog) to6Var.n(0)).id;
            if (j != 0 && j != dlc.h(this.a).e()) {
                a0 = hi6.a0(null, null, 2131748905, lj7.s1(this.a).A1(j, true));
            } else {
                a0 = hi6.M0(2131748906, null);
            }
        } else {
            a0 = hi6.a0(null, null, 2131748908, hi6.G(i, "Chats", new Object[0]));
        }
        this.Q2.f(bm.V2(a0));
    }
}
