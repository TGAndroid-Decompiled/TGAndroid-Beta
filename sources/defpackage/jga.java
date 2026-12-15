package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jga implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final kga b;

    public jga(kga kgaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = kgaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new hq9(this, tL_error, this.a, (byte) 18));
    }
}
