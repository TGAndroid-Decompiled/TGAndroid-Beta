package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oo0 implements RequestDelegate {
    public final byte a;
    public final cqc b;
    public final cqc c;

    public oo0(cqc cqcVar, cqc cqcVar2, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = cqcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.g3(new lz6(tL_error, this.b, this.c));
                return;
            default:
                bm.g3(new og7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
