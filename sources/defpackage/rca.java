package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rca implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final uca b;

    public rca(uca ucaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = ucaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new vu8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 18));
    }
}
