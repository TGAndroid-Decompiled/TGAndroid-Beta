package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fga implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final iga b;

    public fga(iga igaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = igaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new gy8(this, tLObject, this.a, tL_error, (byte) 19));
    }
}
