package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class vq0 {
    public static void a(e eVar, int i, TLRPC.User user) {
        if (eVar != null && user != null) {
            String r = ogc.r(user);
            if (user.bot && user.bot_can_edit) {
                String M0 = ve6.M0(2131753036, null);
                String M02 = ve6.M0(2131748920, null);
                uq0 uq0Var = new uq0(i, user, (byte) 0);
                qz4 qz4Var = qz4.o2;
                ?? obj = new Object();
                obj.a = M0;
                obj.b = M02;
                obj.c = uq0Var;
                qz4.Z0(eVar, false, null, obj);
                return;
            }
            p31.b0(eVar).t(gl.T2(ve6.a0(null, null, 2131753037, r)), null).j();
        }
    }
}
