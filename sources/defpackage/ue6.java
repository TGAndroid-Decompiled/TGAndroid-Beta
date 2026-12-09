package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ue6 implements Runnable {
    public final byte a;
    public final wc8 b;

    public ue6(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                wc8Var.a();
                return;
            case 1:
                if (wc8Var.P != null && !wc8Var.V) {
                    bm.r(wc8Var.W);
                    wc8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = wc8Var.P;
                    ConnectionsManager.getInstance(wc8Var.O).sendRequestTyped(getgroupcallstars, new tc((byte) 0), new pg2(wc8Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                bm.r(wc8Var.e0);
                e41 e41Var = wc8Var.a0;
                if (e41Var != null) {
                    e41Var.b();
                    wc8Var.a0 = null;
                }
                long j = wc8Var.S;
                if (j > 0) {
                    wc8Var.S = 0L;
                    wc8Var.T = true;
                    wc8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                wc8Var.i();
                return;
            default:
                wc8Var.e.O(true);
                wc8Var.n.O(true);
                return;
        }
    }
}
