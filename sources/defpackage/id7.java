package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class id7 implements Runnable {
    public final String a;
    public final String b;
    public final ep7 c;
    public final sr7 d;
    public final pd7 e;

    public id7(pd7 pd7Var, String str, String str2, ep7 ep7Var, sr7 sr7Var) {
        this.e = pd7Var;
        this.a = str;
        this.b = str2;
        this.c = ep7Var;
        this.d = sr7Var;
    }

    @Override
    public final void run() {
        pd7 pd7Var = this.e;
        if (pd7Var.C0 == this) {
            pd7Var.C0 = null;
            TLRPC.User user = pd7Var.A0;
            if (user == null && !pd7Var.z0) {
                String str = this.b;
                pd7Var.u0 = str;
                ep7 ep7Var = this.c;
                TLObject c2 = ep7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    pd7Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = pd7Var.u0;
                pd7Var.x0 = ConnectionsManager.getInstance(pd7Var.f).sendRequest(tL_contacts_resolveUsername, new xv0((Object) this, str, (Object) ep7Var, (Object) this.d, (byte) 9));
            } else if (pd7Var.z0) {
            } else {
                pd7Var.T(true, user, this.a, "");
            }
        }
    }
}
