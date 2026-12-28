package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class q77 implements Runnable {
    public final String a;
    public final String b;
    public final gj7 c;
    public final xl7 d;
    public final x77 e;

    public q77(x77 x77Var, String str, String str2, gj7 gj7Var, xl7 xl7Var) {
        this.e = x77Var;
        this.a = str;
        this.b = str2;
        this.c = gj7Var;
        this.d = xl7Var;
    }

    @Override
    public final void run() {
        x77 x77Var = this.e;
        if (x77Var.C0 == this) {
            x77Var.C0 = null;
            qzc qzcVar = x77Var.A0;
            if (qzcVar == null && !x77Var.z0) {
                String str = this.b;
                x77Var.u0 = str;
                gj7 gj7Var = this.c;
                TLObject g2 = gj7Var.g2(str);
                if (g2 instanceof qzc) {
                    x77Var.R((qzc) g2);
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.username = x77Var.u0;
                x77Var.x0 = ConnectionsManager.getInstance(x77Var.f).sendRequest(tLMethod, new rv0((Object) this, str, (Object) gj7Var, (Object) this.d, (byte) 9));
            } else if (x77Var.z0) {
            } else {
                x77Var.T(true, qzcVar, this.a, "");
            }
        }
    }
}
