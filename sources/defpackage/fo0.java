package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fo0 implements RequestDelegate {
    public final byte a;
    public final qic b;
    public final qic c;

    public fo0(qic qicVar, qic qicVar2, byte b) {
        this.a = b;
        this.b = qicVar;
        this.c = qicVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pl.e3(new bw6(tL_error, this.b, this.c));
                return;
            default:
                pl.e3(new dd7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
