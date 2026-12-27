package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class am6 implements Runnable {
    public final byte a;
    public final tl8 b;

    public am6(tl8 tl8Var, byte b) {
        this.a = b;
        this.b = tl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl8 tl8Var = this.b;
        switch (b) {
            case 0:
                tl8Var.a();
                return;
            case 1:
                if (tl8Var.S != null && !tl8Var.b0) {
                    an.r(tl8Var.c0);
                    tl8Var.b0 = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = tl8Var.S;
                    ConnectionsManager.getInstance(tl8Var.R).sendRequestTyped(tLMethod, new oc((byte) 0), new vi2(tl8Var, (Object) tLMethod, (byte) 28));
                    return;
                }
                return;
            case 2:
                an.r(tl8Var.h0);
                q51 q51Var = tl8Var.d0;
                if (q51Var != null) {
                    q51Var.b();
                    tl8Var.d0 = null;
                }
                long j = tl8Var.V;
                if (j > 0) {
                    tl8Var.V = 0L;
                    tl8Var.W = true;
                    tl8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                tl8Var.i();
                return;
            default:
                tl8Var.e.O(true);
                tl8Var.n.O(true);
                return;
        }
    }
}
