package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aea implements RequestDelegate {
    public final TLRPC.TL_messages_startHistoryImport a;
    public final bea b;

    public aea(bea beaVar, TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport) {
        this.b = beaVar;
        this.a = tL_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new ts9(this, tL_error, this.a, (byte) 15));
    }
}
