package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class i86 extends ija {
    public final m86 Q2;

    public i86(m86 m86Var, Context context, String str, String str2, ysb ysbVar) {
        super(context, null, str, false, str2, false, ysbVar);
        this.Q2 = m86Var;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (gl6Var != null && gl6Var.m() == 1) {
            long j = ((TLRPC.Dialog) gl6Var.n(0)).id;
            if (j != 0 && j != bgc.h(this.a).e()) {
                a0 = ve6.a0(null, null, 2131748930, fg7.s1(this.a).A1(j, true));
            } else {
                a0 = ve6.M0(2131748931, null);
            }
        } else {
            a0 = ve6.a0(null, null, 2131748933, ve6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(gl.T2(a0));
    }
}
