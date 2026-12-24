package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
public final class hm6 implements Runnable {
    public final byte a;
    public final yl8 b;

    public hm6(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                yl8Var.a();
                return;
            case 1:
                if (yl8Var.S != null && !yl8Var.b0) {
                    cn.r(yl8Var.c0);
                    yl8Var.b0 = true;
                    TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = new TLMethod_phone_getGroupCallStars();
                    tLMethod_phone_getGroupCallStars.call = yl8Var.S;
                    ConnectionsManager.getInstance(yl8Var.R).sendRequestTyped(tLMethod_phone_getGroupCallStars, new oc((byte) 0), new ej2(yl8Var, tLMethod_phone_getGroupCallStars, (byte) 28));
                    return;
                }
                return;
            case 2:
                cn.r(yl8Var.h0);
                w51 w51Var = yl8Var.d0;
                if (w51Var != null) {
                    w51Var.b();
                    yl8Var.d0 = null;
                }
                long j = yl8Var.V;
                if (j > 0) {
                    yl8Var.V = 0L;
                    yl8Var.W = true;
                    yl8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                yl8Var.i();
                return;
            default:
                yl8Var.e.O(true);
                yl8Var.n.O(true);
                return;
        }
    }
}
