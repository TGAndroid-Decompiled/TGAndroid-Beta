package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class tr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = klc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = fi6.M0(2131753038, null);
                String M02 = fi6.M0(2131748895, null);
                sr0 sr0Var = new sr0(i, user, (byte) 0);
                r25 r25Var = r25.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = sr0Var;
                r25.Z0(eVar, false, null, obj);
                return;
            }
            m41.b0(eVar).t(bm.V2(fi6.a0(null, null, 2131753039, r)), null).j();
        }
    }
}
