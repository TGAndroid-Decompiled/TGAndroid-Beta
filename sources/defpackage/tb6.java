package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class tb6 extends qna {
    public final xb6 Q2;

    public tb6(xb6 xb6Var, Context context, String str, String str2, rxb rxbVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = xb6Var;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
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
            a0 = fi6.a0(null, null, 2131748908, fi6.G(i, "Chats", new Object[0]));
        }
        this.Q2.f(bm.V2(a0));
    }
}
