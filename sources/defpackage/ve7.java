package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
public final class ve7 implements Runnable {
    public final String a;
    public final String b;
    public final pq7 c;
    public final et7 d;
    public final cf7 e;

    public ve7(cf7 cf7Var, String str, String str2, pq7 pq7Var, et7 et7Var) {
        this.e = cf7Var;
        this.a = str;
        this.b = str2;
        this.c = pq7Var;
        this.d = et7Var;
    }

    @Override
    public final void run() {
        cf7 cf7Var = this.e;
        if (cf7Var.C0 == this) {
            cf7Var.C0 = null;
            TLRPC.User user = cf7Var.A0;
            if (user == null && !cf7Var.z0) {
                String str = this.b;
                cf7Var.u0 = str;
                pq7 pq7Var = this.c;
                TLObject f2 = pq7Var.f2(str);
                if (f2 instanceof TLRPC.User) {
                    cf7Var.R((TLRPC.User) f2);
                    return;
                }
                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                tLMethod_contacts_resolveUsername.username = cf7Var.u0;
                cf7Var.x0 = ConnectionsManager.getInstance(cf7Var.f).sendRequest(tLMethod_contacts_resolveUsername, new ww0((Object) this, str, (Object) pq7Var, (Object) this.d, (byte) 9));
            } else if (cf7Var.z0) {
            } else {
                cf7Var.T(true, user, this.a, "");
            }
        }
    }
}
