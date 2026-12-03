package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e2b implements RequestDelegate {
    public final byte a;
    public final c3b b;

    public e2b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new h1b(c3bVar, tLObject, (byte) 1));
                return;
            case 1:
                pl.e3(new h1b(c3bVar, tLObject, (byte) 2));
                return;
            case 2:
                pl.e3(new h1b(c3bVar, tLObject, (byte) 3));
                return;
            case 3:
                pl.e3(new h1b(c3bVar, tLObject, (byte) 4));
                return;
            default:
                pl.e3(new h1b(c3bVar, tLObject, (byte) 0));
                return;
        }
    }
}
