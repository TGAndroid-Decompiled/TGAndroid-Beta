package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_initHistoryImport;
public final class spa implements RequestDelegate {
    public final TLMethod_messages_initHistoryImport a;
    public final vpa b;

    public spa(vpa vpaVar, TLMethod_messages_initHistoryImport tLMethod_messages_initHistoryImport) {
        this.b = vpaVar;
        this.a = tLMethod_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new q69(this, tLObject, this.a, tL_error, (byte) 18));
    }
}
