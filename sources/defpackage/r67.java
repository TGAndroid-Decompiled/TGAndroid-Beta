package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r67 implements Runnable {
    public final String a;
    public final String b;
    public final li7 c;
    public final zk7 d;
    public final y67 e;

    public r67(y67 y67Var, String str, String str2, li7 li7Var, zk7 zk7Var) {
        this.e = y67Var;
        this.a = str;
        this.b = str2;
        this.c = li7Var;
        this.d = zk7Var;
    }

    @Override
    public final void run() {
        y67 y67Var = this.e;
        if (y67Var.z0 == this) {
            y67Var.z0 = null;
            TLRPC.User user = y67Var.x0;
            if (user == null && !y67Var.w0) {
                String str = this.b;
                y67Var.r0 = str;
                li7 li7Var = this.c;
                TLObject c2 = li7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    y67Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = y67Var.r0;
                y67Var.u0 = ConnectionsManager.getInstance(y67Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) li7Var, (Object) this.d, (byte) 9));
            } else if (y67Var.w0) {
            } else {
                y67Var.T(true, user, this.a, "");
            }
        }
    }
}
