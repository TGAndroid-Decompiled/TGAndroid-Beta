package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class b96 extends yja {
    public final f96 Q2;

    public b96(f96 f96Var, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = f96Var;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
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
            a0 = of6.a0(null, null, 2131748933, of6.G(i, "Chats", new Object[0]));
        }
        this.Q2.e(ol.T2(a0));
    }
}
