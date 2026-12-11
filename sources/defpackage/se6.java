package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class se6 implements Runnable {
    public final byte a;
    public final nc8 b;

    public se6(nc8 nc8Var, byte b) {
        this.a = b;
        this.b = nc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nc8 nc8Var = this.b;
        switch (b) {
            case 0:
                nc8Var.a();
                return;
            case 1:
                if (nc8Var.P != null && !nc8Var.V) {
                    am.r(nc8Var.W);
                    nc8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = nc8Var.P;
                    ConnectionsManager.getInstance(nc8Var.O).sendRequestTyped(getgroupcallstars, new sc((byte) 0), new og2(nc8Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                am.r(nc8Var.e0);
                e41 e41Var = nc8Var.a0;
                if (e41Var != null) {
                    e41Var.b();
                    nc8Var.a0 = null;
                }
                long j = nc8Var.S;
                if (j > 0) {
                    nc8Var.S = 0L;
                    nc8Var.T = true;
                    nc8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                nc8Var.i();
                return;
            default:
                nc8Var.e.O(true);
                nc8Var.n.O(true);
                return;
        }
    }
}
