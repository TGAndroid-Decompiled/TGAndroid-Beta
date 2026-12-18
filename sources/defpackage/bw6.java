package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class bw6 extends tva {
    public final cw6 T2;

    public bw6(cw6 cw6Var, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = cw6Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        fw6 fw6Var = this.T2.O;
        if (!z) {
            return;
        }
        if (cu6Var != null && cu6Var.m() == 1) {
            long j = ((TLRPC.Dialog) cu6Var.n(0)).id;
            if (j != 0 && j != fw6Var.getUserConfig().e()) {
                a0 = on6.a0(null, null, 2131748869, fw6Var.getMessagesController().A1(j, true));
            } else {
                a0 = on6.M0(2131748870, null);
            }
        } else {
            a0 = on6.a0(null, null, 2131748872, on6.G(i, "Chats", new Object[0]));
        }
        w41 Q = d51.b0(fw6Var).Q(2131624029, 36, cm.V2(a0));
        Q.s = false;
        Q.k(true);
    }
}
