package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h57 implements Runnable {
    public final String a;
    public final String b;
    public final yg7 c;
    public final oj7 d;
    public final o57 e;

    public h57(o57 o57Var, String str, String str2, yg7 yg7Var, oj7 oj7Var) {
        this.e = o57Var;
        this.a = str;
        this.b = str2;
        this.c = yg7Var;
        this.d = oj7Var;
    }

    @Override
    public final void run() {
        o57 o57Var = this.e;
        if (o57Var.z0 == this) {
            o57Var.z0 = null;
            TLRPC.User user = o57Var.x0;
            if (user == null && !o57Var.w0) {
                String str = this.b;
                o57Var.r0 = str;
                yg7 yg7Var = this.c;
                TLObject c2 = yg7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    o57Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = o57Var.r0;
                o57Var.u0 = ConnectionsManager.getInstance(o57Var.f).sendRequest(tL_contacts_resolveUsername, new yu0((Object) this, str, (Object) yg7Var, (Object) this.d, (byte) 9));
            } else if (o57Var.w0) {
            } else {
                o57Var.T(true, user, this.a, "");
            }
        }
    }
}
