package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ec6 implements Runnable {
    public final byte a;
    public final h98 b;

    public ec6(h98 h98Var, byte b) {
        this.a = b;
        this.b = h98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h98 h98Var = this.b;
        switch (b) {
            case 0:
                h98Var.a();
                return;
            case 1:
                if (h98Var.P != null && !h98Var.V) {
                    gl.r(h98Var.W);
                    h98Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = h98Var.P;
                    ConnectionsManager.getInstance(h98Var.O).sendRequestTyped(getgroupcallstars, new hc((byte) 0), new tf2(h98Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                gl.r(h98Var.e0);
                h31 h31Var = h98Var.a0;
                if (h31Var != null) {
                    h31Var.b();
                    h98Var.a0 = null;
                }
                long j = h98Var.S;
                if (j > 0) {
                    h98Var.S = 0L;
                    h98Var.T = true;
                    h98Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                h98Var.i();
                return;
            default:
                h98Var.e.O(true);
                h98Var.n.O(true);
                return;
        }
    }
}
