package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class on6 implements RequestDelegate {
    public final byte a;
    public final do6 b;

    public on6(do6 do6Var, byte b) {
        this.a = b;
        this.b = do6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        do6 do6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y96(do6Var, tL_error, (byte) 26));
                return;
            default:
                pl.e3(new nn6(do6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
