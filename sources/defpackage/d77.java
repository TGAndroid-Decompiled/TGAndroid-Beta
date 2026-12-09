package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d77 implements Runnable {
    public final String a;
    public final String b;
    public final xi7 c;
    public final ml7 d;
    public final k77 e;

    public d77(k77 k77Var, String str, String str2, xi7 xi7Var, ml7 ml7Var) {
        this.e = k77Var;
        this.a = str;
        this.b = str2;
        this.c = xi7Var;
        this.d = ml7Var;
    }

    @Override
    public final void run() {
        k77 k77Var = this.e;
        if (k77Var.z0 == this) {
            k77Var.z0 = null;
            TLRPC.User user = k77Var.x0;
            if (user == null && !k77Var.w0) {
                String str = this.b;
                k77Var.r0 = str;
                xi7 xi7Var = this.c;
                TLObject c2 = xi7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    k77Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = k77Var.r0;
                k77Var.u0 = ConnectionsManager.getInstance(k77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) xi7Var, (Object) this.d, (byte) 9));
            } else if (k77Var.w0) {
            } else {
                k77Var.T(true, user, this.a, "");
            }
        }
    }
}
