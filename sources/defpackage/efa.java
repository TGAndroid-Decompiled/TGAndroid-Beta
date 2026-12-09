package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class efa implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final hfa b;

    public efa(hfa hfaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = hfaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new nx8(this, tLObject, this.a, tL_error, (byte) 18));
    }
}
