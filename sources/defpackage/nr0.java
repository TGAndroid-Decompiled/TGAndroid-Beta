package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class nr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = ijc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = fg6.M0(2131753037, null);
                String M02 = fg6.M0(2131748921, null);
                mr0 mr0Var = new mr0(i, user, (byte) 0);
                z05 z05Var = z05.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = mr0Var;
                z05.Z0(eVar, false, null, obj);
                return;
            }
            h41.b0(eVar).t(ul.U2(fg6.a0(null, null, 2131753038, r)), null).j();
        }
    }
}
