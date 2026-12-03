package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d2b implements RequestDelegate {
    public final byte a;
    public final b3b b;

    public d2b(b3b b3bVar, byte b) {
        this.a = b;
        this.b = b3bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        b3b b3bVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 1));
                return;
            case 1:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 2));
                return;
            case 2:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 3));
                return;
            case 3:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 4));
                return;
            default:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 0));
                return;
        }
    }
}
