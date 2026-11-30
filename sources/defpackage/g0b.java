package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g0b implements RequestDelegate {
    public final byte a;
    public final e1b b;

    public g0b(e1b e1bVar, byte b) {
        this.a = b;
        this.b = e1bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        e1b e1bVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new jza(e1bVar, tLObject, (byte) 1));
                return;
            case 1:
                hl.d3(new jza(e1bVar, tLObject, (byte) 2));
                return;
            case 2:
                hl.d3(new jza(e1bVar, tLObject, (byte) 3));
                return;
            case 3:
                hl.d3(new jza(e1bVar, tLObject, (byte) 4));
                return;
            default:
                hl.d3(new jza(e1bVar, tLObject, (byte) 0));
                return;
        }
    }
}
