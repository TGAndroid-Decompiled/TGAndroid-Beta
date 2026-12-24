package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e8b implements RequestDelegate {
    public final byte a;
    public final a9b b;

    public e8b(a9b a9bVar, byte b) {
        this.a = b;
        this.b = a9bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a9b a9bVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 1));
                return;
            case 1:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 2));
                return;
            case 2:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 3));
                return;
            case 3:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 4));
                return;
            default:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 0));
                return;
        }
    }
}
