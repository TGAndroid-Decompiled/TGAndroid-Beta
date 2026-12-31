package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class lc6 implements Runnable {
    public final byte a;
    public final ra8 b;

    public lc6(ra8 ra8Var, byte b) {
        this.a = b;
        this.b = ra8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ra8 ra8Var = this.b;
        switch (b) {
            case 0:
                ra8Var.a();
                return;
            case 1:
                if (ra8Var.S != null && !ra8Var.b0) {
                    pm.r(ra8Var.c0);
                    ra8Var.b0 = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = ra8Var.S;
                    ConnectionsManager.getInstance(ra8Var.R).sendRequestTyped(tLMethod, new mc((byte) 0), new ye2(ra8Var, (Object) tLMethod, (byte) 28));
                    return;
                }
                return;
            case 2:
                pm.r(ra8Var.h0);
                c41 c41Var = ra8Var.d0;
                if (c41Var != null) {
                    c41Var.b();
                    ra8Var.d0 = null;
                }
                long j = ra8Var.V;
                if (j > 0) {
                    ra8Var.V = 0L;
                    ra8Var.W = true;
                    ra8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                ra8Var.i();
                return;
            default:
                ra8Var.e.O(true);
                ra8Var.n.O(true);
                return;
        }
    }
}
