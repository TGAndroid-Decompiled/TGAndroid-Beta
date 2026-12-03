package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v48 implements RequestDelegate {
    public final byte a;
    public final b68 b;

    public v48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.getClass();
                pl.e3(new vh7(b68Var, tL_error, tLObject, (byte) 22));
                return;
            case 1:
                b68Var.getClass();
                pl.e3(new sp7(b68Var, tL_error, (byte) 27));
                return;
            case 2:
                b68Var.getClass();
                pl.e3(new r48(b68Var, (byte) 5));
                return;
            default:
                pl.e3(new sp7(b68Var, tLObject, (byte) 26));
                return;
        }
    }
}
