package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gza implements RequestDelegate {
    public final byte a;
    public final e0b b;

    public gza(e0b e0bVar, byte b) {
        this.a = b;
        this.b = e0bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        e0b e0bVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new jya(e0bVar, tLObject, (byte) 1));
                return;
            case 1:
                hm.c3(new jya(e0bVar, tLObject, (byte) 2));
                return;
            case 2:
                hm.c3(new jya(e0bVar, tLObject, (byte) 3));
                return;
            case 3:
                hm.c3(new jya(e0bVar, tLObject, (byte) 4));
                return;
            default:
                hm.c3(new jya(e0bVar, tLObject, (byte) 0));
                return;
        }
    }
}
