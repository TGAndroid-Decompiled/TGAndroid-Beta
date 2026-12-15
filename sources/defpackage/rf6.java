package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class rf6 implements Runnable {
    public final byte a;
    public final td8 b;

    public rf6(td8 td8Var, byte b) {
        this.a = b;
        this.b = td8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        td8 td8Var = this.b;
        switch (b) {
            case 0:
                td8Var.a();
                return;
            case 1:
                if (td8Var.P != null && !td8Var.V) {
                    bm.r(td8Var.W);
                    td8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = td8Var.P;
                    ConnectionsManager.getInstance(td8Var.O).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new xg2(td8Var, getgroupcallstars, (byte) 26));
                    return;
                }
                return;
            case 2:
                bm.r(td8Var.e0);
                e41 e41Var = td8Var.a0;
                if (e41Var != null) {
                    e41Var.b();
                    td8Var.a0 = null;
                }
                long j = td8Var.S;
                if (j > 0) {
                    td8Var.S = 0L;
                    td8Var.T = true;
                    td8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                td8Var.i();
                return;
            default:
                td8Var.e.O(true);
                td8Var.n.O(true);
                return;
        }
    }
}
