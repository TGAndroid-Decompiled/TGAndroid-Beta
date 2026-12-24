package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class rr0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = moc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = wi6.M0(2131753038, null);
                String M02 = wi6.M0(2131748846, null);
                qr0 qr0Var = new qr0(i, user, (byte) 0);
                e35 e35Var = e35.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = qr0Var;
                e35.b1(eVar, false, null, obj);
                return;
            }
            j41.b0(eVar).t(bm.W2(wi6.a0(null, null, 2131753039, r)), null).j();
        }
    }
}
