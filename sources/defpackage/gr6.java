package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gr6 implements RequestDelegate {
    public final byte a;
    public final sr6 b;

    public gr6(sr6 sr6Var, byte b) {
        this.a = b;
        this.b = sr6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sr6 sr6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new dn6(sr6Var, tL_error, (byte) 12));
                return;
            default:
                nm.h3(new lr6(sr6Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
