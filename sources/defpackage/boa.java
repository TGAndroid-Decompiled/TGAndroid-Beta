package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class boa implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final eoa b;

    public boa(eoa eoaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = eoaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new y49((Object) this, tLObject, (Object) this.a, tL_error, (byte) 20));
    }
}
