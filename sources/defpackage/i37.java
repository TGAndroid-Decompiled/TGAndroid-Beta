package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i37 implements Runnable {
    public final String a;
    public final String b;
    public final ye7 c;
    public final nh7 d;
    public final p37 e;

    public i37(p37 p37Var, String str, String str2, ye7 ye7Var, nh7 nh7Var) {
        this.e = p37Var;
        this.a = str;
        this.b = str2;
        this.c = ye7Var;
        this.d = nh7Var;
    }

    @Override
    public final void run() {
        p37 p37Var = this.e;
        if (p37Var.z0 == this) {
            p37Var.z0 = null;
            TLRPC.User user = p37Var.x0;
            if (user == null && !p37Var.w0) {
                String str = this.b;
                p37Var.r0 = str;
                ye7 ye7Var = this.c;
                TLObject d2 = ye7Var.d2(str);
                if (d2 instanceof TLRPC.User) {
                    p37Var.R((TLRPC.User) d2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = p37Var.r0;
                p37Var.u0 = ConnectionsManager.getInstance(p37Var.f).sendRequest(tL_contacts_resolveUsername, new av0((Object) this, str, (Object) ye7Var, (Object) this.d, (byte) 9));
            } else if (p37Var.w0) {
            } else {
                p37Var.T(true, user, this.a, "");
            }
        }
    }
}
