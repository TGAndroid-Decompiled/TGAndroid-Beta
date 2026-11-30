package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class kq0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = jfc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = xd6.M0(2131753036, null);
                String M02 = xd6.M0(2131748920, null);
                jq0 jq0Var = new jq0(i, user, (byte) 0);
                ty4 ty4Var = ty4.s2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = jq0Var;
                ty4.f1(eVar, false, null, obj);
                return;
            }
            e31.b0(eVar).t(hl.T2(xd6.a0(null, null, 2131753037, r)), null).j();
        }
    }
}
