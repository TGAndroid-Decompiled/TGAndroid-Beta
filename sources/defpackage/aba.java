package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aba implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final bba b;

    public aba(bba bbaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = bbaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new oq9((Object) this, tL_error, (TLObject) this.a, (byte) 14));
    }
}
