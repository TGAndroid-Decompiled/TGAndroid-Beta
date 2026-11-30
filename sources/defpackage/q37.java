package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q37 implements Runnable {
    public final String a;
    public final String b;
    public final ef7 c;
    public final uh7 d;
    public final x37 e;

    public q37(x37 x37Var, String str, String str2, ef7 ef7Var, uh7 uh7Var) {
        this.e = x37Var;
        this.a = str;
        this.b = str2;
        this.c = ef7Var;
        this.d = uh7Var;
    }

    @Override
    public final void run() {
        x37 x37Var = this.e;
        if (x37Var.z0 == this) {
            x37Var.z0 = null;
            TLRPC.User user = x37Var.x0;
            if (user == null && !x37Var.w0) {
                String str = this.b;
                x37Var.r0 = str;
                ef7 ef7Var = this.c;
                TLObject c2 = ef7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    x37Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = x37Var.r0;
                x37Var.u0 = ConnectionsManager.getInstance(x37Var.f).sendRequest(tL_contacts_resolveUsername, new au0((Object) this, str, (Object) ef7Var, (Object) this.d, (byte) 9));
            } else if (x37Var.w0) {
            } else {
                x37Var.T(true, user, this.a, "");
            }
        }
    }
}
