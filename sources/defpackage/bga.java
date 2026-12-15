package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bga implements RequestDelegate {
    public final TLRPC.TL_messages_initHistoryImport a;
    public final ega b;

    public bga(ega egaVar, TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport) {
        this.b = egaVar;
        this.a = tL_messages_initHistoryImport;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new cy8(this, tLObject, this.a, tL_error, (byte) 19));
    }
}
