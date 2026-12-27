package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ne7 implements Runnable {
    public final String a;
    public final String b;
    public final kq7 c;
    public final at7 d;
    public final ue7 e;

    public ne7(ue7 ue7Var, String str, String str2, kq7 kq7Var, at7 at7Var) {
        this.e = ue7Var;
        this.a = str;
        this.b = str2;
        this.c = kq7Var;
        this.d = at7Var;
    }

    @Override
    public final void run() {
        ue7 ue7Var = this.e;
        if (ue7Var.C0 == this) {
            ue7Var.C0 = null;
            TLRPC.User user = ue7Var.A0;
            if (user == null && !ue7Var.z0) {
                String str = this.b;
                ue7Var.u0 = str;
                kq7 kq7Var = this.c;
                TLObject g2 = kq7Var.g2(str);
                if (g2 instanceof TLRPC.User) {
                    ue7Var.R((TLRPC.User) g2);
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.username = ue7Var.u0;
                ue7Var.x0 = ConnectionsManager.getInstance(ue7Var.f).sendRequest(tLMethod, new rw0((Object) this, str, (Object) kq7Var, (Object) this.d, (byte) 9));
            } else if (ue7Var.z0) {
            } else {
                ue7Var.T(true, user, this.a, "");
            }
        }
    }
}
