package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jea implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final mea b;

    public jea(mea meaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = meaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new iw8(this, tLObject, this.a, tL_error, (byte) 18));
    }
}
