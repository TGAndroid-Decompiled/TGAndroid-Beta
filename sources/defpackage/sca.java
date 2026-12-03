package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sca implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final tca b;

    public sca(tca tcaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = tcaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new hs9((Object) this, tL_error, (TLObject) this.a, (byte) 14));
    }
}
