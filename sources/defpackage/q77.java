package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q77 implements Runnable {
    public final String a;
    public final String b;
    public final mj7 c;
    public final am7 d;
    public final x77 e;

    public q77(x77 x77Var, String str, String str2, mj7 mj7Var, am7 am7Var) {
        this.e = x77Var;
        this.a = str;
        this.b = str2;
        this.c = mj7Var;
        this.d = am7Var;
    }

    @Override
    public final void run() {
        x77 x77Var = this.e;
        if (x77Var.z0 == this) {
            x77Var.z0 = null;
            TLRPC.User user = x77Var.x0;
            if (user == null && !x77Var.w0) {
                String str = this.b;
                x77Var.r0 = str;
                mj7 mj7Var = this.c;
                TLObject c2 = mj7Var.c2(str);
                if (c2 instanceof TLRPC.User) {
                    x77Var.R((TLRPC.User) c2);
                    return;
                }
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = x77Var.r0;
                x77Var.u0 = ConnectionsManager.getInstance(x77Var.f).sendRequest(tL_contacts_resolveUsername, new jv0((Object) this, str, (Object) mj7Var, (Object) this.d, (byte) 9));
            } else if (x77Var.w0) {
            } else {
                x77Var.T(true, user, this.a, "");
            }
        }
    }
}
