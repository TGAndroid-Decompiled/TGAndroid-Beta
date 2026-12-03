package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ba1 extends yja {
    public final ky0 Q2;

    public ba1(Context context, String str, String str2, rtb rtbVar, ky0 ky0Var) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = ky0Var;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (zl6Var != null && zl6Var.m() == 1) {
            long j = ((TLRPC.Dialog) zl6Var.n(0)).id;
            if (j != 0 && j != xgc.h(this.a).e()) {
                a0 = of6.a0(null, null, 2131748930, yg7.s1(this.a).A1(j, true));
            } else {
                a0 = of6.M0(2131748931, null);
            }
        } else {
            if (zl6Var == null) {
                m = 1;
            } else {
                m = zl6Var.m();
            }
            a0 = of6.a0(null, null, 2131748933, of6.G(m, "Chats", new Object[0]));
        }
        t31 Q = new b41(this.Q2.E, this.H0).Q(2131624029, 36, ol.T2(a0));
        Q.s = false;
        Q.j();
    }
}
