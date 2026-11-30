package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class d91 extends dia {
    public final nx0 U2;

    public d91(Context context, String str, String str2, trb trbVar, nx0 nx0Var) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = nx0Var;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (ik6Var != null && ik6Var.m() == 1) {
            long j = ((TLRPC.Dialog) ik6Var.n(0)).id;
            if (j != 0 && j != wec.h(this.a).e()) {
                a0 = xd6.a0(null, null, 2131748930, ef7.s1(this.a).A1(j, true));
            } else {
                a0 = xd6.M0(2131748931, null);
            }
        } else {
            if (ik6Var == null) {
                m = 1;
            } else {
                m = ik6Var.m();
            }
            a0 = xd6.a0(null, null, 2131748933, xd6.G(m, "Chats", new Object[0]));
        }
        w21 Q = new e31(this.U2.F, this.J0).Q(2131624029, 36, hl.T2(a0));
        Q.s = false;
        Q.j();
    }
}
