package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lq6 implements RequestDelegate {
    public final byte a;
    public final xq6 b;

    public lq6(xq6 xq6Var, byte b) {
        this.a = b;
        this.b = xq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xq6 xq6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new vm6(xq6Var, tL_error, (byte) 10));
                return;
            default:
                nm.h3(new qq6(xq6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
