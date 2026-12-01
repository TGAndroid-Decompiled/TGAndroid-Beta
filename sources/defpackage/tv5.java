package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tv5 implements RequestDelegate {
    public final byte a;
    public final wv5 b;

    public tv5(wv5 wv5Var, byte b) {
        this.a = b;
        this.b = wv5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wv5 wv5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new uv5(wv5Var, tL_error, tLObject, (byte) 0));
                return;
            default:
                gl.d3(new tj5(wv5Var, tL_error, (byte) 11));
                return;
        }
    }
}
