package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g6b implements RequestDelegate {
    public final byte a;
    public final d7b b;

    public g6b(d7b d7bVar, byte b) {
        this.a = b;
        this.b = d7bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        d7b d7bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 1));
                return;
            case 1:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 2));
                return;
            case 2:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 3));
                return;
            case 3:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 4));
                return;
            default:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 0));
                return;
        }
    }
}
