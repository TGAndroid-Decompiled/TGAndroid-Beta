package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class jd6 implements Runnable {
    public final byte a;
    public final kb8 b;

    public jd6(kb8 kb8Var, byte b) {
        this.a = b;
        this.b = kb8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kb8 kb8Var = this.b;
        switch (b) {
            case 0:
                kb8Var.a();
                return;
            case 1:
                if (kb8Var.P != null && !kb8Var.V) {
                    pl.r(kb8Var.W);
                    kb8Var.V = true;
                    TL_phone.getGroupCallStars getgroupcallstars = new TL_phone.getGroupCallStars();
                    getgroupcallstars.call = kb8Var.P;
                    ConnectionsManager.getInstance(kb8Var.O).sendRequestTyped(getgroupcallstars, new qc((byte) 0), new gg2(kb8Var, getgroupcallstars, (byte) 27));
                    return;
                }
                return;
            case 2:
                pl.r(kb8Var.e0);
                u31 u31Var = kb8Var.a0;
                if (u31Var != null) {
                    u31Var.b();
                    kb8Var.a0 = null;
                }
                long j = kb8Var.S;
                if (j > 0) {
                    kb8Var.S = 0L;
                    kb8Var.T = true;
                    kb8Var.n(new TLRPC.TL_textWithEntities(), j);
                    return;
                }
                kb8Var.i();
                return;
            default:
                kb8Var.e.O(true);
                kb8Var.n.O(true);
                return;
        }
    }
}
