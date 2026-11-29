package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class kr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = nec.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = nd6.M0(2131753012, null);
                String M02 = nd6.M0(2131748896, null);
                jr0 jr0Var = new jr0(i, user, (byte) 0);
                uy4 uy4Var = uy4.s2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = jr0Var;
                uy4.f1(eVar, false, null, obj);
                return;
            }
            d41.b0(eVar).t(hm.S2(nd6.a0(null, null, 2131753013, r)), null).j();
        }
    }
}
