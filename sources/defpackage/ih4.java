package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ih4 implements RequestDelegate {
    public final byte a;
    public final gi4 b;

    public ih4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new c24(gi4Var, tLObject, (byte) 27));
                return;
            default:
                gi4Var.getClass();
                ol.d3(new dx2(gi4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
