package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t9a implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final u9a b;

    public t9a(u9a u9aVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = u9aVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new hp9((Object) this, tL_error, (TLObject) this.a, (byte) 14));
    }
}
