package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ec6 implements Runnable {
    public final byte a;
    public final l98 b;

    public ec6(l98 l98Var, byte b) {
        this.a = b;
        this.b = l98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l98 l98Var = this.b;
        switch (b) {
            case 0:
                l98Var.a();
                return;
            case 1:
                if (l98Var.P != null && !l98Var.V) {
                    gl.r(l98Var.W);
                    l98Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = l98Var.P;
                    ConnectionsManager.getInstance(l98Var.O).sendRequestTyped(getgroupcallstars, new hc((byte) 0), new tf2(l98Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                gl.r(l98Var.e0);
                h31 h31Var = l98Var.a0;
                if (h31Var != null) {
                    h31Var.b();
                    l98Var.a0 = null;
                }
                long j = l98Var.S;
                if (j > 0) {
                    l98Var.S = 0L;
                    l98Var.T = true;
                    l98Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                l98Var.i();
                return;
            default:
                l98Var.e.O(true);
                l98Var.n.O(true);
                return;
        }
    }
}
