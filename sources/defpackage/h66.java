package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class h66 extends xga {
    public final l66 U2;

    public h66(l66 l66Var, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = l66Var;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (ej6Var != null && ej6Var.m() == 1) {
            long j = ((TLRPC.Dialog) ej6Var.n(0)).id;
            if (j != 0 && j != pdc.h(this.a).e()) {
                a0 = sc6.a0(null, null, 2131748930, ce7.s1(this.a).A1(j, true));
            } else {
                a0 = sc6.M0(2131748931, null);
            }
        } else {
            a0 = sc6.a0(null, null, 2131748933, sc6.G(i, "Chats", new Object[0]));
        }
        this.U2.e(gl.T2(a0));
    }
}
