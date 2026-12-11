package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class vp6 extends gma {
    public final wp6 Q2;

    public vp6(wp6 wp6Var, Context context, String str, String str2, ewb ewbVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = wp6Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        zp6 zp6Var = this.Q2.L;
        if (!z) {
            return;
        }
        if (vn6Var != null && vn6Var.m() == 1) {
            long j = ((TLRPC.Dialog) vn6Var.n(0)).id;
            if (j != 0 && j != zp6Var.getUserConfig().e()) {
                a0 = jh6.a0(null, null, 2131748914, zp6Var.getMessagesController().A1(j, true));
            } else {
                a0 = jh6.M0(2131748915, null);
            }
        } else {
            a0 = jh6.a0(null, null, 2131748917, jh6.G(i, "Chats", new Object[0]));
        }
        e41 Q = m41.b0(zp6Var).Q(2131624029, 36, am.V2(a0));
        Q.s = false;
        Q.k(true);
    }
}
