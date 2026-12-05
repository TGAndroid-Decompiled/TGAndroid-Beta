package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f68 implements RequestDelegate {
    public final byte a;
    public final k78 b;

    public f68(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.getClass();
                pl.e3(new wh7(k78Var, tL_error, tLObject, (byte) 23));
                return;
            case 1:
                k78Var.getClass();
                pl.e3(new s38(k78Var, tL_error, (byte) 7));
                return;
            case 2:
                k78Var.getClass();
                pl.e3(new b68(k78Var, (byte) 5));
                return;
            default:
                pl.e3(new s38(k78Var, tLObject, (byte) 6));
                return;
        }
    }
}
