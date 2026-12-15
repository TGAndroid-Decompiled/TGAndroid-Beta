package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class qf6 implements Runnable {
    public final byte a;
    public final sd8 b;

    public qf6(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.a();
                return;
            case 1:
                if (sd8Var.P != null && !sd8Var.V) {
                    bm.r(sd8Var.W);
                    sd8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = sd8Var.P;
                    ConnectionsManager.getInstance(sd8Var.O).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new xg2(sd8Var, getgroupcallstars, (byte) 26));
                    return;
                }
                return;
            case 2:
                bm.r(sd8Var.e0);
                e41 e41Var = sd8Var.a0;
                if (e41Var != null) {
                    e41Var.b();
                    sd8Var.a0 = null;
                }
                long j = sd8Var.S;
                if (j > 0) {
                    sd8Var.S = 0L;
                    sd8Var.T = true;
                    sd8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                sd8Var.i();
                return;
            default:
                sd8Var.e.O(true);
                sd8Var.n.O(true);
                return;
        }
    }
}
