package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a9b implements RequestDelegate {
    public final byte a;
    public final hab b;

    public a9b(hab habVar, byte b) {
        this.a = b;
        this.b = habVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hab habVar = this.b;
        switch (b) {
            case 0:
                habVar.i0(tLObject);
                return;
            default:
                habVar.j0(tLObject);
                return;
        }
    }
}
