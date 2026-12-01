package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aca implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final bca b;

    public aca(bca bcaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = bcaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new ls9(this, tL_error, this.a, (byte) 13));
    }
}
