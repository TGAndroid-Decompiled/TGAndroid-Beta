package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lea implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final mea b;

    public lea(mea meaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = meaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new et9(this, tL_error, this.a, (byte) 15));
    }
}
