package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class p77 implements Runnable {
    public final String a;
    public final String b;
    public final lj7 c;
    public final zl7 d;
    public final w77 e;

    public p77(w77 w77Var, String str, String str2, lj7 lj7Var, zl7 zl7Var) {
        this.e = w77Var;
        this.a = str;
        this.b = str2;
        this.c = lj7Var;
        this.d = zl7Var;
    }

    @Override
    public final void run() {
        w77 w77Var = this.e;
        if (w77Var.z0 == this) {
            w77Var.z0 = null;
            TLRPC.User user = w77Var.x0;
            if (user == null && !w77Var.w0) {
                String str = this.b;
                w77Var.r0 = str;
                lj7 lj7Var = this.c;
                TLObject c2 = lj7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    w77Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = w77Var.r0;
                w77Var.u0 = ConnectionsManager.getInstance(w77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) lj7Var, (Object) this.d, (byte) 9));
            } else if (w77Var.w0) {
            } else {
                w77Var.T(true, user, this.a, "");
            }
        }
    }
}
