package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fc1 extends jxa {
    public final i01 T2;

    public fc1(Context context, String str, String str2, h8c h8cVar, i01 i01Var) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = i01Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (mv6Var != null && mv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) mv6Var.n(0)).id;
            if (j != 0 && j != hwc.h(this.a).e()) {
                a0 = xo6.a0(null, null, 2131748823, pq7.v1(this.a).D1(j, true));
            } else {
                a0 = xo6.M0(2131748824, null);
            }
        } else {
            if (mv6Var == null) {
                m = 1;
            } else {
                m = mv6Var.m();
            }
            a0 = xo6.a0(null, null, 2131748826, xo6.G(m, "Chats", new Object[0]));
        }
        w51 Q = new d61(this.T2.H, this.K0).Q(2131624029, 36, cn.W2(a0));
        Q.s = false;
        Q.j();
    }
}
