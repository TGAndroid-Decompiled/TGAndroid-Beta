package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hj6 implements RequestDelegate {
    public final byte a;
    public final qj6 b;
    public final String c;

    public hj6(qj6 qj6Var, String str, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new jj6(qj6Var, tL_error, str, tLObject));
                return;
            default:
                pl.e3(new jj6(qj6Var, tL_error, tLObject, str));
                return;
        }
    }
}
