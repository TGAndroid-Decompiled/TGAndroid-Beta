package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class js0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = muc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = on6.M0(2131753038, null);
                String M02 = on6.M0(2131748859, null);
                is0 is0Var = new is0(i, user, (byte) 0);
                y65 y65Var = y65.r2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = is0Var;
                y65.a1(eVar, false, null, obj);
                return;
            }
            d51.b0(eVar).t(cm.V2(on6.a0(null, null, 2131753039, r)), null).j();
        }
    }
}
