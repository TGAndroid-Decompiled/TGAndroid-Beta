package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
public final class uoa implements RequestDelegate {
    public final TLMethod_messages_startHistoryImport a;
    public final voa b;

    public uoa(voa voaVar, TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport) {
        this.b = voaVar;
        this.a = tLMethod_messages_startHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new ig9(this, tL_error, this.a, (byte) 25));
    }
}
