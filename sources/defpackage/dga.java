package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dga implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final ega b;

    public dga(ega egaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = egaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new aq9(this, tL_error, this.a, (byte) 18));
    }
}
