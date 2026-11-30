package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r9a implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final u9a b;

    public r9a(u9a u9aVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = u9aVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new rr8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 18));
    }
}
