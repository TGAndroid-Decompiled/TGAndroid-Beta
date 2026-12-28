package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class vf6 implements Runnable {
    public final byte a;
    public final qd8 b;

    public vf6(qd8 qd8Var, byte b) {
        this.a = b;
        this.b = qd8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd8 qd8Var = this.b;
        switch (b) {
            case 0:
                qd8Var.a();
                return;
            case 1:
                if (qd8Var.S != null && !qd8Var.b0) {
                    nm.r(qd8Var.c0);
                    qd8Var.b0 = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = qd8Var.S;
                    ConnectionsManager.getInstance(qd8Var.R).sendRequestTyped(tLMethod, new lc((byte) 0), new jg2(qd8Var, (Object) tLMethod, (byte) 28));
                    return;
                }
                return;
            case 2:
                nm.r(qd8Var.h0);
                n41 n41Var = qd8Var.d0;
                if (n41Var != null) {
                    n41Var.b();
                    qd8Var.d0 = null;
                }
                long j = qd8Var.V;
                if (j > 0) {
                    qd8Var.V = 0L;
                    qd8Var.W = true;
                    qd8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                qd8Var.i();
                return;
            default:
                qd8Var.e.O(true);
                qd8Var.n.O(true);
                return;
        }
    }
}
