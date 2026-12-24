package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
public final class fia implements RequestDelegate {
    public final TLMethod_messages_startHistoryImport a;
    public final gia b;

    public fia(gia giaVar, TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport) {
        this.b = giaVar;
        this.a = tLMethod_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new za9(this, tL_error, this.a, (byte) 24));
    }
}
