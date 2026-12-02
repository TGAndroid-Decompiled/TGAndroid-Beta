package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eo0 implements RequestDelegate {
    public final byte a;
    public final qic b;
    public final qic c;

    public eo0(qic qicVar, qic qicVar2, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = qicVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new aw6(tL_error, this.b, this.c));
                return;
            default:
                ol.d3(new rd7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
