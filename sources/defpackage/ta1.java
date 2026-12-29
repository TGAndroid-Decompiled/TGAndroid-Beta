package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ta1 extends noa {
    public final dz0 T2;

    public ta1(Context context, String str, String str2, ule uleVar, dz0 dz0Var) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = dz0Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (sp6Var != null && sp6Var.m() == 1) {
            long j = ((g0c) sp6Var.n(0)).id;
            if (j != 0 && j != t9f.h(this.a).e()) {
                a0 = fj6.a0(null, null, 2131748826, mk7.w1(this.a).E1(j, true));
            } else {
                a0 = fj6.M0(2131748827, null);
            }
        } else {
            if (sp6Var == null) {
                m = 1;
            } else {
                m = sp6Var.m();
            }
            a0 = fj6.a0(null, null, 2131748829, fj6.G(m, "Chats", new Object[0]));
        }
        o41 Q = new v41(this.T2.H, this.K0).Q(2131624029, 36, nm.X2(a0));
        Q.s = false;
        Q.j();
    }
}
