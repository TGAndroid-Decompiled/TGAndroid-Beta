package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r3b implements RequestDelegate {
    public final byte a;
    public final o4b b;

    public r3b(o4b o4bVar, byte b) {
        this.a = b;
        this.b = o4bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 1));
                return;
            case 1:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 2));
                return;
            case 2:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 3));
                return;
            case 3:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 4));
                return;
            default:
                pl.e3(new u2b(o4bVar, tLObject, (byte) 0));
                return;
        }
    }
}
