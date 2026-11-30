package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o27 implements Runnable {
    public final String a;
    public final String b;
    public final ce7 c;
    public final rg7 d;
    public final v27 e;

    public o27(v27 v27Var, String str, String str2, ce7 ce7Var, rg7 rg7Var) {
        this.e = v27Var;
        this.a = str;
        this.b = str2;
        this.c = ce7Var;
        this.d = rg7Var;
    }

    @Override
    public final void run() {
        v27 v27Var = this.e;
        if (v27Var.z0 == this) {
            v27Var.z0 = null;
            TLRPC.User user = v27Var.x0;
            if (user == null && !v27Var.w0) {
                String str = this.b;
                v27Var.r0 = str;
                ce7 ce7Var = this.c;
                TLObject c2 = ce7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    v27Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = v27Var.r0;
                v27Var.u0 = ConnectionsManager.getInstance(v27Var.f).sendRequest(tL_contacts_resolveUsername, new au0((Object) this, str, (Object) ce7Var, (Object) this.d, (byte) 9));
            } else if (v27Var.w0) {
            } else {
                v27Var.T(true, user, this.a, "");
            }
        }
    }
}
