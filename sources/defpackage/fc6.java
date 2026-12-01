package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class fc6 implements Runnable {
    public final byte a;
    public final k98 b;

    public fc6(k98 k98Var, byte b) {
        this.a = b;
        this.b = k98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k98 k98Var = this.b;
        switch (b) {
            case 0:
                k98Var.a();
                return;
            case 1:
                if (k98Var.P != null && !k98Var.V) {
                    gl.r(k98Var.W);
                    k98Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = k98Var.P;
                    ConnectionsManager.getInstance(k98Var.O).sendRequestTyped(getgroupcallstars, new hc((byte) 0), new tf2(k98Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                gl.r(k98Var.e0);
                h31 h31Var = k98Var.a0;
                if (h31Var != null) {
                    h31Var.b();
                    k98Var.a0 = null;
                }
                long j = k98Var.S;
                if (j > 0) {
                    k98Var.S = 0L;
                    k98Var.T = true;
                    k98Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                k98Var.i();
                return;
            default:
                k98Var.e.O(true);
                k98Var.n.O(true);
                return;
        }
    }
}
