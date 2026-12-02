package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nn6 implements RequestDelegate {
    public final byte a;
    public final co6 b;

    public nn6(co6 co6Var, byte b) {
        this.a = b;
        this.b = co6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        co6 co6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new x96(co6Var, tL_error, (byte) 26));
                return;
            default:
                ol.d3(new mn6(co6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
