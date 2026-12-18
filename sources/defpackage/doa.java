package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class doa implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final eoa b;

    public doa(eoa eoaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = eoaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new es9(this, tL_error, this.a, (byte) 21));
    }
}
