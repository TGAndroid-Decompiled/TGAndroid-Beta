package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t57 implements Runnable {
    public final String a;
    public final String b;
    public final kh7 c;
    public final ak7 d;
    public final a67 e;

    public t57(a67 a67Var, String str, String str2, kh7 kh7Var, ak7 ak7Var) {
        this.e = a67Var;
        this.a = str;
        this.b = str2;
        this.c = kh7Var;
        this.d = ak7Var;
    }

    @Override
    public final void run() {
        a67 a67Var = this.e;
        if (a67Var.z0 == this) {
            a67Var.z0 = null;
            TLRPC.User user = a67Var.x0;
            if (user == null && !a67Var.w0) {
                String str = this.b;
                a67Var.r0 = str;
                kh7 kh7Var = this.c;
                TLObject c2 = kh7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    a67Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = a67Var.r0;
                a67Var.u0 = ConnectionsManager.getInstance(a67Var.f).sendRequest(tL_contacts_resolveUsername, new zu0((Object) this, str, (Object) kh7Var, (Object) this.d, (byte) 9));
            } else if (a67Var.w0) {
            } else {
                a67Var.T(true, user, this.a, "");
            }
        }
    }
}
