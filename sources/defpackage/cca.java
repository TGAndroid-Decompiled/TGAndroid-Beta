package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cca implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final fca b;

    public cca(fca fcaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = fcaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new eu8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 18));
    }
}
