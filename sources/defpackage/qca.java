package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qca implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final tca b;

    public qca(tca tcaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = tcaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new uu8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 18));
    }
}
