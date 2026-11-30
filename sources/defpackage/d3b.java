package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d3b implements RequestDelegate {
    public final byte a;
    public final k4b b;

    public d3b(k4b k4bVar, byte b) {
        this.a = b;
        this.b = k4bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k4b k4bVar = this.b;
        switch (b) {
            case 0:
                k4bVar.g0(tLObject);
                return;
            default:
                k4bVar.h0(tLObject);
                return;
        }
    }
}
