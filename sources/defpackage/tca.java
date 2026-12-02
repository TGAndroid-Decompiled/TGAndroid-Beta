package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tca implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final uca b;

    public tca(uca ucaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = ucaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new is9((Object) this, tL_error, (TLObject) this.a, (byte) 14));
    }
}
