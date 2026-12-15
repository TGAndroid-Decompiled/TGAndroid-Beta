package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d6b implements RequestDelegate {
    public final byte a;
    public final a7b b;

    public d6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 1));
                return;
            case 1:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 2));
                return;
            case 2:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 3));
                return;
            case 3:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 4));
                return;
            default:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 0));
                return;
        }
    }
}
