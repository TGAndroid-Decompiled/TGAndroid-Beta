package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
public final class soa implements RequestDelegate {
    public final TLMethod_messages_initHistoryImport a;
    public final voa b;

    public soa(voa voaVar, TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport) {
        this.b = voaVar;
        this.a = tLMethod_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new r59(this, tLObject, this.a, tL_error, (byte) 18));
    }
}
