package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qo0 implements RequestDelegate {
    public final byte a;
    public final cnc b;
    public final cnc c;

    public qo0(cnc cncVar, cnc cncVar2, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = cncVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new ly6(tL_error, this.b, this.c));
                return;
            default:
                bm.f3(new eg7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
