package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class n96 extends fla {
    public final r96 Q2;

    public n96(r96 r96Var, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = r96Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (lm6Var != null && lm6Var.m() == 1) {
            long j = ((TLRPC.Dialog) lm6Var.n(0)).id;
            if (j != 0 && j != nic.h(this.a).e()) {
                a0 = ag6.a0(null, null, 2131748930, kh7.s1(this.a).A1(j, true));
            } else {
                a0 = ag6.M0(2131748931, null);
            }
        } else {
            a0 = ag6.a0(null, null, 2131748933, ag6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(pl.U2(a0));
    }
}
