package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class hr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = lhc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = of6.M0(2131753036, null);
                String M02 = of6.M0(2131748920, null);
                gr0 gr0Var = new gr0(i, user, (byte) 0);
                j05 j05Var = j05.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = gr0Var;
                j05.Z0(eVar, false, null, obj);
                return;
            }
            b41.b0(eVar).t(ol.T2(of6.a0(null, null, 2131753037, r)), null).j();
        }
    }
}
