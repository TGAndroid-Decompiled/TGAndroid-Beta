package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rk6 implements RequestDelegate {
    public final byte a;
    public final zk6 b;

    public rk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    zk6Var.getMessagesController().d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    zk6Var.getMessagesController().d4((y1d) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof rcd) {
                    rcd rcdVar = (rcd) tLObject;
                    zk6Var.getMessagesController().b4(rcdVar.pts, -1, rcdVar.pts_count);
                    return;
                }
                zk6Var.getClass();
                return;
        }
    }
}
