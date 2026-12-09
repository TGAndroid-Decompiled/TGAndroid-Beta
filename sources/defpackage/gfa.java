package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gfa implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final hfa b;

    public gfa(hfa hfaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = hfaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new zt9(this, tL_error, this.a, (byte) 15));
    }
}
