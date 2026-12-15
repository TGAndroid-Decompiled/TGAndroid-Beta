package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hga implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final kga b;

    public hga(kga kgaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = kgaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new iy8(this, tLObject, this.a, tL_error, (byte) 19));
    }
}
