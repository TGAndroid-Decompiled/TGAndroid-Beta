package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class um6 implements RequestDelegate {
    public final byte a;
    public final jn6 b;

    public um6(jn6 jn6Var, byte b) {
        this.a = b;
        this.b = jn6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jn6 jn6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new d96(jn6Var, tL_error, (byte) 26));
                return;
            default:
                gl.d3(new tm6(jn6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
