package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ma1 extends gma {
    public final vy0 Q2;

    public ma1(Context context, String str, String str2, ewb ewbVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = vy0Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (vn6Var != null && vn6Var.m() == 1) {
            long j = ((TLRPC.Dialog) vn6Var.n(0)).id;
            if (j != 0 && j != djc.h(this.a).e()) {
                a0 = jh6.a0(null, null, 2131748914, li7.s1(this.a).A1(j, true));
            } else {
                a0 = jh6.M0(2131748915, null);
            }
        } else {
            if (vn6Var == null) {
                m = 1;
            } else {
                m = vn6Var.m();
            }
            a0 = jh6.a0(null, null, 2131748917, jh6.G(m, "Chats", new Object[0]));
        }
        e41 Q = new m41(this.Q2.E, this.H0).Q(2131624029, 36, am.V2(a0));
        Q.s = false;
        Q.j();
    }
}
