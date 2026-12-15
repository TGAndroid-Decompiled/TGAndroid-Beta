package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mab implements RequestDelegate {
    public final byte a;
    public final tbb b;

    public mab(tbb tbbVar, byte b) {
        this.a = b;
        this.b = tbbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tbb tbbVar = this.b;
        switch (b) {
            case 0:
                tbbVar.j0(tLObject);
                return;
            default:
                tbbVar.k0(tLObject);
                return;
        }
    }
}
