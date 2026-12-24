package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
public final class fg6 implements Runnable {
    public final byte a;
    public final kf8 b;

    public fg6(kf8 kf8Var, byte b) {
        this.a = b;
        this.b = kf8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kf8 kf8Var = this.b;
        switch (b) {
            case 0:
                kf8Var.a();
                return;
            case 1:
                if (kf8Var.P != null && !kf8Var.V) {
                    bm.r(kf8Var.W);
                    kf8Var.V = true;
                    TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = new TLMethod_phone_getGroupCallStars();
                    tLMethod_phone_getGroupCallStars.call = kf8Var.P;
                    ConnectionsManager.getInstance(kf8Var.O).sendRequestTyped(tLMethod_phone_getGroupCallStars, new tc((byte) 0), new xg2(kf8Var, tLMethod_phone_getGroupCallStars, (byte) 26));
                    return;
                }
                return;
            case 2:
                bm.r(kf8Var.e0);
                b41 b41Var = kf8Var.a0;
                if (b41Var != null) {
                    b41Var.b();
                    kf8Var.a0 = null;
                }
                long j = kf8Var.S;
                if (j > 0) {
                    kf8Var.S = 0L;
                    kf8Var.T = true;
                    kf8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                kf8Var.i();
                return;
            default:
                kf8Var.e.O(true);
                kf8Var.n.O(true);
                return;
        }
    }
}
