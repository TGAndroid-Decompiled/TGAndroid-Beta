package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s77 implements Runnable {
    public final String a;
    public final String b;
    public final oj7 c;
    public final cm7 d;
    public final z77 e;

    public s77(z77 z77Var, String str, String str2, oj7 oj7Var, cm7 cm7Var) {
        this.e = z77Var;
        this.a = str;
        this.b = str2;
        this.c = oj7Var;
        this.d = cm7Var;
    }

    @Override
    public final void run() {
        z77 z77Var = this.e;
        if (z77Var.z0 == this) {
            z77Var.z0 = null;
            TLRPC.User user = z77Var.x0;
            if (user == null && !z77Var.w0) {
                String str = this.b;
                z77Var.r0 = str;
                oj7 oj7Var = this.c;
                TLObject c2 = oj7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    z77Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = z77Var.r0;
                z77Var.u0 = ConnectionsManager.getInstance(z77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) oj7Var, (Object) this.d, (byte) 9));
            } else if (z77Var.w0) {
            } else {
                z77Var.T(true, user, this.a, "");
            }
        }
    }
}
