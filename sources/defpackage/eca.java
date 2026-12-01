package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eca implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final fca b;

    public eca(fca fcaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = fcaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new sr9((Object) this, tL_error, (TLObject) this.a, (byte) 14));
    }
}
