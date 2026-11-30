package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class gb6 implements Runnable {
    public final byte a;
    public final h88 b;

    public gb6(h88 h88Var, byte b) {
        this.a = b;
        this.b = h88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h88 h88Var = this.b;
        switch (b) {
            case 0:
                h88Var.a();
                return;
            case 1:
                if (h88Var.P != null && !h88Var.V) {
                    hl.r(h88Var.W);
                    h88Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = h88Var.P;
                    ConnectionsManager.getInstance(h88Var.O).sendRequestTyped(getgroupcallstars, new ic((byte) 0), new af2(h88Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                hl.r(h88Var.e0);
                w21 w21Var = h88Var.a0;
                if (w21Var != null) {
                    w21Var.b();
                    h88Var.a0 = null;
                }
                long j = h88Var.S;
                if (j > 0) {
                    h88Var.S = 0L;
                    h88Var.T = true;
                    h88Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                h88Var.i();
                return;
            default:
                h88Var.e.O(true);
                h88Var.n.O(true);
                return;
        }
    }
}
