package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nl6 implements RequestDelegate {
    public final byte a;
    public final cm6 b;

    public nl6(cm6 cm6Var, byte b) {
        this.a = b;
        this.b = cm6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new x56(cm6Var, tL_error, (byte) 27));
                return;
            default:
                hm.c3(new ml6(cm6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
