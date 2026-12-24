package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class jt0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = uwc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = xo6.M0(2131753006, null);
                String M02 = xo6.M0(2131748813, null);
                it0 it0Var = new it0(i, user, (byte) 0);
                g85 g85Var = g85.r2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = it0Var;
                g85.b1(eVar, false, null, obj);
                return;
            }
            d61.b0(eVar).t(cn.W2(xo6.a0(null, null, 2131753007, r)), null).j();
        }
    }
}
