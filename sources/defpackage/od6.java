package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class od6 implements Runnable {
    public final byte a;
    public final rb8 b;

    public od6(rb8 rb8Var, byte b) {
        this.a = b;
        this.b = rb8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rb8 rb8Var = this.b;
        switch (b) {
            case 0:
                rb8Var.a();
                return;
            case 1:
                if (rb8Var.P != null && !rb8Var.V) {
                    ul.r(rb8Var.W);
                    rb8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = rb8Var.P;
                    ConnectionsManager.getInstance(rb8Var.O).sendRequestTyped(getgroupcallstars, new sc((byte) 0), new lg2(rb8Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                ul.r(rb8Var.e0);
                z31 z31Var = rb8Var.a0;
                if (z31Var != null) {
                    z31Var.b();
                    rb8Var.a0 = null;
                }
                long j = rb8Var.S;
                if (j > 0) {
                    rb8Var.S = 0L;
                    rb8Var.T = true;
                    rb8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                rb8Var.i();
                return;
            default:
                rb8Var.e.O(true);
                rb8Var.n.O(true);
                return;
        }
    }
}
