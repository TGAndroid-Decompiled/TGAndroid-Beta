package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class gb1 extends tva {
    public final jz0 T2;

    public gb1(Context context, String str, String str2, f6c f6cVar, jz0 jz0Var) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = jz0Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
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
            if (cu6Var == null) {
                m = 1;
            } else {
                m = cu6Var.m();
            }
            a0 = on6.a0(null, null, 2131748872, on6.G(m, "Chats", new Object[0]));
        }
        w41 Q = new d51(this.T2.H, this.K0).Q(2131624029, 36, cm.V2(a0));
        Q.s = false;
        Q.j();
    }
}
