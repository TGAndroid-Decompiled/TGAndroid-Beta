package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sf4 implements RequestDelegate {
    public final byte a;
    public final qg4 b;

    public sf4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new hy3(qg4Var, tLObject, (byte) 28));
                return;
            default:
                qg4Var.getClass();
                hl.d3(new uf4(qg4Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
