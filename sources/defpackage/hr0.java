package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class hr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = mhc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = pf6.M0(2131753036, null);
                String M02 = pf6.M0(2131748920, null);
                gr0 gr0Var = new gr0(i, user, (byte) 0);
                k05 k05Var = k05.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = gr0Var;
                k05.Z0(eVar, false, null, obj);
                return;
            }
            b41.b0(eVar).t(ol.T2(pf6.a0(null, null, 2131753037, r)), null).j();
        }
    }
}
