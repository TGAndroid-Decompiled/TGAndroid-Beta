package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j57 implements Runnable {
    public final String a;
    public final String b;
    public final ah7 c;
    public final pj7 d;
    public final q57 e;

    public j57(q57 q57Var, String str, String str2, ah7 ah7Var, pj7 pj7Var) {
        this.e = q57Var;
        this.a = str;
        this.b = str2;
        this.c = ah7Var;
        this.d = pj7Var;
    }

    @Override
    public final void run() {
        q57 q57Var = this.e;
        if (q57Var.z0 == this) {
            q57Var.z0 = null;
            TLRPC.User user = q57Var.x0;
            if (user == null && !q57Var.w0) {
                String str = this.b;
                q57Var.r0 = str;
                ah7 ah7Var = this.c;
                TLObject c2 = ah7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    q57Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = q57Var.r0;
                q57Var.u0 = ConnectionsManager.getInstance(q57Var.f).sendRequest(tL_contacts_resolveUsername, new zu0((Object) this, str, (Object) ah7Var, (Object) this.d, (byte) 9));
            } else if (q57Var.w0) {
            } else {
                q57Var.T(true, user, this.a, "");
            }
        }
    }
}
