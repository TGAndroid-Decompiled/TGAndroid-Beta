package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eo0 implements RequestDelegate {
    public final byte a;
    public final pic b;
    public final pic c;

    public eo0(pic picVar, pic picVar2, byte b) {
        this.a = b;
        this.b = picVar;
        this.c = picVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new zv6(tL_error, this.b, this.c));
                return;
            default:
                ol.d3(new qd7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
