package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u8b implements RequestDelegate {
    public final byte a;
    public final z9b b;

    public u8b(z9b z9bVar, byte b) {
        this.a = b;
        this.b = z9bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                z9bVar.q0(tLObject);
                return;
            default:
                z9bVar.r0(tLObject);
                return;
        }
    }
}
