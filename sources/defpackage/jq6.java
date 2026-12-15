package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jq6 implements RequestDelegate {
    public final byte a;
    public final yq6 b;

    public jq6(yq6 yq6Var, byte b) {
        this.a = b;
        this.b = yq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        yq6 yq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qo6(yq6Var, tL_error, (byte) 1));
                return;
            default:
                bm.f3(new iq6(yq6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
