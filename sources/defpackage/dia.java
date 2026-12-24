package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
public final class dia implements RequestDelegate {
    public final TLMethod_messages_initHistoryImport a;
    public final gia b;

    public dia(gia giaVar, TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport) {
        this.b = giaVar;
        this.a = tLMethod_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zz8((Object) this, tLObject, (Object) this.a, tL_error, (byte) 17));
    }
}
