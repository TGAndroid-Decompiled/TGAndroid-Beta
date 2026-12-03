package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mn6 implements RequestDelegate {
    public final byte a;
    public final bo6 b;

    public mn6(bo6 bo6Var, byte b) {
        this.a = b;
        this.b = bo6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bo6 bo6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new w96(bo6Var, tL_error, (byte) 26));
                return;
            default:
                ol.d3(new ln6(bo6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
