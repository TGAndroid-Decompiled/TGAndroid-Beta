package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gga implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final hga b;

    public gga(hga hgaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = hgaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new eq9(this, tL_error, this.a, (byte) 18));
    }
}
