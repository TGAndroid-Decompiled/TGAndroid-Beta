package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class ir0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = bjc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = ag6.M0(2131753036, null);
                String M02 = ag6.M0(2131748920, null);
                hr0 hr0Var = new hr0(i, user, (byte) 0);
                t05 t05Var = t05.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = hr0Var;
                t05.Z0(eVar, false, null, obj);
                return;
            }
            c41.b0(eVar).t(pl.U2(ag6.a0(null, null, 2131753037, r)), null).j();
        }
    }
}
