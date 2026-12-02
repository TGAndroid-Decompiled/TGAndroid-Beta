package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ox0 implements RequestDelegate {
    public final byte a;
    public final px0 b;

    public ox0(px0 px0Var, byte b) {
        this.a = b;
        this.b = px0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        px0 px0Var = this.b;
        switch (b) {
            case 0:
                ux0 ux0Var = px0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    zg7.s1(ux0Var.I).X3((TLRPC.TL_updates) tLObject, false);
                }
                ol.d3(new tw0(ux0Var, (byte) 16));
                return;
            default:
                ol.d3(new rv0(px0Var, tLObject, tL_error, (byte) 2));
                return;
        }
    }
}
