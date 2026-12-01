package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o47 implements Runnable {
    public final String a;
    public final String b;
    public final fg7 c;
    public final vi7 d;
    public final v47 e;

    public o47(v47 v47Var, String str, String str2, fg7 fg7Var, vi7 vi7Var) {
        this.e = v47Var;
        this.a = str;
        this.b = str2;
        this.c = fg7Var;
        this.d = vi7Var;
    }

    @Override
    public final void run() {
        v47 v47Var = this.e;
        if (v47Var.z0 == this) {
            v47Var.z0 = null;
            TLRPC.User user = v47Var.x0;
            if (user == null && !v47Var.w0) {
                String str = this.b;
                v47Var.r0 = str;
                fg7 fg7Var = this.c;
                TLObject c2 = fg7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    v47Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = v47Var.r0;
                v47Var.u0 = ConnectionsManager.getInstance(v47Var.f).sendRequest(tL_contacts_resolveUsername, new mu0((Object) this, str, (Object) fg7Var, (Object) this.d, (byte) 9));
            } else if (v47Var.w0) {
            } else {
                v47Var.T(true, user, this.a, "");
            }
        }
    }
}
