package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gjb implements RequestDelegate {
    public final byte a;
    public final mkb b;

    public gjb(mkb mkbVar, byte b) {
        this.a = b;
        this.b = mkbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mkb mkbVar = this.b;
        switch (b) {
            case 0:
                mkbVar.p0(tLObject);
                return;
            default:
                mkbVar.q0(tLObject);
                return;
        }
    }
}
