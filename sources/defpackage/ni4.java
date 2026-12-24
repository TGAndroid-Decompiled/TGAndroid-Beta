package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ni4 implements RequestDelegate {
    public final byte a;
    public final kj4 b;

    public ni4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new z24(kj4Var, tLObject, (byte) 28));
                return;
            default:
                kj4Var.getClass();
                bm.g3(new n13(kj4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
