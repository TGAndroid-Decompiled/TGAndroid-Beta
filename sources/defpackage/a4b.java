package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a4b implements RequestDelegate {
    public final byte a;
    public final x4b b;

    public a4b(x4b x4bVar, byte b) {
        this.a = b;
        this.b = x4bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        x4b x4bVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 1));
                return;
            case 1:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 2));
                return;
            case 2:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 3));
                return;
            case 3:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 4));
                return;
            default:
                ul.e3(new d3b(x4bVar, tLObject, (byte) 0));
                return;
        }
    }
}
