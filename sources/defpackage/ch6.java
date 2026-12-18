package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ch6 extends tva {
    public final gh6 T2;

    public ch6(gh6 gh6Var, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = gh6Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (!z) {
            return;
        }
        if (cu6Var != null && cu6Var.m() == 1) {
            long j = ((TLRPC.Dialog) cu6Var.n(0)).id;
            if (j != 0 && j != ztc.h(this.a).e()) {
                a0 = on6.a0(null, null, 2131748869, ep7.s1(this.a).A1(j, true));
            } else {
                a0 = on6.M0(2131748870, null);
            }
        } else {
            a0 = on6.a0(null, null, 2131748872, on6.G(i, "Chats", new Object[0]));
        }
        this.T2.f(cm.V2(a0));
    }
}
