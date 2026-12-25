package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
public final class em6 implements Runnable {
    public final byte a;
    public final yk8 b;

    public em6(yk8 yk8Var, byte b) {
        this.a = b;
        this.b = yk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yk8 yk8Var = this.b;
        switch (b) {
            case 0:
                yk8Var.a();
                return;
            case 1:
                if (yk8Var.S != null && !yk8Var.b0) {
                    cn.r(yk8Var.c0);
                    yk8Var.b0 = true;
                    TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = new TLMethod_phone_getGroupCallStars();
                    tLMethod_phone_getGroupCallStars.call = yk8Var.S;
                    ConnectionsManager.getInstance(yk8Var.R).sendRequestTyped(tLMethod_phone_getGroupCallStars, new oc((byte) 0), new cj2(yk8Var, tLMethod_phone_getGroupCallStars, (byte) 28));
                    return;
                }
                return;
            case 2:
                cn.r(yk8Var.h0);
                u51 u51Var = yk8Var.d0;
                if (u51Var != null) {
                    u51Var.b();
                    yk8Var.d0 = null;
                }
                long j = yk8Var.V;
                if (j > 0) {
                    yk8Var.V = 0L;
                    yk8Var.W = true;
                    yk8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                yk8Var.i();
                return;
            default:
                yk8Var.e.O(true);
                yk8Var.n.O(true);
                return;
        }
    }
}
