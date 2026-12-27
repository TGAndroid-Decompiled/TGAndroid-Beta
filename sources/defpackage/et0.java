package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class et0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = zfe.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = qo6.M0(2131753006, null);
                String M02 = qo6.M0(2131748816, null);
                dt0 dt0Var = new dt0(i, user, (byte) 0);
                b85 b85Var = b85.r2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = dt0Var;
                b85.b1(eVar, false, null, obj);
                return;
            }
            x51.b0(eVar).t(an.X2(qo6.a0(null, null, 2131753007, r)), null).j();
        }
    }
}
