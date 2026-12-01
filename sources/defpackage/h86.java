package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class h86 extends fja {
    public final l86 Q2;

    public h86(l86 l86Var, Context context, String str, String str2, vsb vsbVar) {
        super(context, null, str, false, str2, false, vsbVar);
        this.Q2 = l86Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (fl6Var != null && fl6Var.m() == 1) {
            long j = ((TLRPC.Dialog) fl6Var.n(0)).id;
            if (j != 0 && j != yfc.h(this.a).e()) {
                a0 = ue6.a0(null, null, 2131748930, fg7.s1(this.a).A1(j, true));
            } else {
                a0 = ue6.M0(2131748931, null);
            }
        } else {
            a0 = ue6.a0(null, null, 2131748933, ue6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(gl.T2(a0));
    }
}
