package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class p91 extends jja {
    public final yx0 Q2;

    public p91(Context context, String str, String str2, atb atbVar, yx0 yx0Var) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = yx0Var;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (fl6Var != null && fl6Var.m() == 1) {
            long j = ((TLRPC.Dialog) fl6Var.n(0)).id;
            if (j != 0 && j != dgc.h(this.a).e()) {
                a0 = ue6.a0(null, null, 2131748930, fg7.s1(this.a).A1(j, true));
            } else {
                a0 = ue6.M0(2131748931, null);
            }
        } else {
            if (fl6Var == null) {
                m = 1;
            } else {
                m = fl6Var.m();
            }
            a0 = ue6.a0(null, null, 2131748933, ue6.G(m, "Chats", new Object[0]));
        }
        h31 Q = new p31(this.Q2.E, this.H0).Q(2131624029, 36, gl.T2(a0));
        Q.s = false;
        Q.j();
    }
}
