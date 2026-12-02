package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ow5 implements RequestDelegate {
    public final byte a;
    public final rw5 b;

    public ow5(rw5 rw5Var, byte b) {
        this.a = b;
        this.b = rw5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rw5 rw5Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new pw5(rw5Var, tL_error, tLObject, (byte) 0));
                return;
            default:
                ol.d3(new ok5(rw5Var, tL_error, (byte) 11));
                return;
        }
    }
}
