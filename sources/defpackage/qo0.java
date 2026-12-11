package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qo0 implements RequestDelegate {
    public final byte a;
    public final xkc b;
    public final xkc c;

    public qo0(xkc xkcVar, xkc xkcVar2, byte b) {
        this.a = b;
        this.b = xkcVar;
        this.c = xkcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                am.f3(new kx6(tL_error, this.b, this.c));
                return;
            default:
                am.f3(new bf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
