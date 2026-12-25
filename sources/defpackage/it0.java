package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class it0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = lvc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = uo6.M0(2131753006, null);
                String M02 = uo6.M0(2131748816, null);
                ht0 ht0Var = new ht0(i, user, (byte) 0);
                e85 e85Var = e85.r2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = ht0Var;
                e85.b1(eVar, false, null, obj);
                return;
            }
            b61.b0(eVar).t(cn.W2(uo6.a0(null, null, 2131753007, r)), null).j();
        }
    }
}
