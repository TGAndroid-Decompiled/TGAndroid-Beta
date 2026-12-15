package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class uq6 extends wna {
    public final vq6 Q2;

    public uq6(vq6 vq6Var, Context context, String str, String str2, cyb cybVar) {
        super(context, null, str, false, str2, false, cybVar);
        this.Q2 = vq6Var;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        yq6 yq6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (wo6Var != null && wo6Var.m() == 1) {
            long j = ((TLRPC.Dialog) wo6Var.n(0)).id;
            if (j != 0 && j != yq6Var.getUserConfig().e()) {
                a0 = ki6.a0(null, null, 2131748905, yq6Var.getMessagesController().A1(j, true));
            } else {
                a0 = ki6.M0(2131748906, null);
            }
        } else {
            a0 = ki6.a0(null, null, 2131748908, ki6.G(i, "Chats", new Object[0]));
        }
        e41 Q = m41.b0(yq6Var).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.k(true);
    }
}
