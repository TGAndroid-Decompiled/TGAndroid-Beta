package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class bc6 extends rma {
    public final fc6 T2;

    public bc6(fc6 fc6Var, Context context, String str, String str2, wie wieVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = fc6Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (xo6Var != null && xo6Var.m() == 1) {
            long j = ((yxb) xo6Var.n(0)).id;
            if (j != 0 && j != b6f.h(this.a).e()) {
                a0 = ki6.a0(null, null, 2131748826, gj7.w1(this.a).E1(j, true));
            } else {
                a0 = ki6.M0(2131748827, null);
            }
        } else {
            a0 = ki6.a0(null, null, 2131748829, ki6.G(i, "Chats", new Object[0]));
        }
        this.T2.f(nm.X2(a0));
    }
}
