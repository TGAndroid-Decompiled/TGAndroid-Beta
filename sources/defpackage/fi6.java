package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class fi6 extends bxa {
    public final ji6 T2;

    public fi6(ji6 ji6Var, Context context, String str, String str2, krd krdVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = ji6Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (fv6Var != null && fv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) fv6Var.n(0)).id;
            if (j != 0 && j != mfe.h(this.a).e()) {
                a0 = qo6.a0(null, null, 2131748826, kq7.w1(this.a).E1(j, true));
            } else {
                a0 = qo6.M0(2131748827, null);
            }
        } else {
            a0 = qo6.a0(null, null, 2131748829, qo6.G(i, "Chats", new Object[0]));
        }
        this.T2.f(an.X2(a0));
    }
}
