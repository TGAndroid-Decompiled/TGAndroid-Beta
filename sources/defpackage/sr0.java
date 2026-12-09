package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class sr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = bkc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = kh6.M0(2131753037, null);
                String M02 = kh6.M0(2131748912, null);
                rr0 rr0Var = new rr0(i, user, (byte) 0);
                d25 d25Var = d25.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = rr0Var;
                d25.Z0(eVar, false, null, obj);
                return;
            }
            m41.b0(eVar).t(bm.V2(kh6.a0(null, null, 2131753038, r)), null).j();
        }
    }
}
