package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class pa1 extends una {
    public final vy0 Q2;

    public pa1(Context context, String str, String str2, ayb aybVar, vy0 vy0Var) {
        super(context, null, str, false, str2, false, aybVar);
        this.Q2 = vy0Var;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (uo6Var != null && uo6Var.m() == 1) {
            long j = ((TLRPC.Dialog) uo6Var.n(0)).id;
            if (j != 0 && j != glc.h(this.a).e()) {
                a0 = ii6.a0(null, null, 2131748905, mj7.s1(this.a).A1(j, true));
            } else {
                a0 = ii6.M0(2131748906, null);
            }
        } else {
            if (uo6Var == null) {
                m = 1;
            } else {
                m = uo6Var.m();
            }
            a0 = ii6.a0(null, null, 2131748908, ii6.G(m, "Chats", new Object[0]));
        }
        e41 Q = new m41(this.Q2.E, this.H0).Q(2131624029, 36, bm.V2(a0));
        Q.s = false;
        Q.j();
    }
}
