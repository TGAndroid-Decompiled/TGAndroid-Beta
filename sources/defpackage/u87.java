package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
public final class u87 implements Runnable {
    public final String a;
    public final String b;
    public final pk7 c;
    public final en7 d;
    public final b97 e;

    public u87(b97 b97Var, String str, String str2, pk7 pk7Var, en7 en7Var) {
        this.e = b97Var;
        this.a = str;
        this.b = str2;
        this.c = pk7Var;
        this.d = en7Var;
    }

    @Override
    public final void run() {
        b97 b97Var = this.e;
        if (b97Var.z0 == this) {
            b97Var.z0 = null;
            TLRPC.User user = b97Var.x0;
            if (user == null && !b97Var.w0) {
                String str = this.b;
                b97Var.r0 = str;
                pk7 pk7Var = this.c;
                TLObject e2 = pk7Var.e2(str);
                if (e2 instanceof TLRPC.User) {
                    b97Var.R((TLRPC.User) e2);
                    return;
                }
                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                tLMethod_contacts_resolveUsername.username = b97Var.r0;
                b97Var.u0 = ConnectionsManager.getInstance(b97Var.f).sendRequest(tLMethod_contacts_resolveUsername, new fv0((Object) this, str, (Object) pk7Var, (Object) this.d, (byte) 9));
            } else if (b97Var.w0) {
            } else {
                b97Var.T(true, user, this.a, "");
            }
        }
    }
}
