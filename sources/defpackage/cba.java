package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cba implements RequestDelegate {
    public final Runnable a;
    public final dba b;

    public cba(dba dbaVar, Runnable runnable) {
        this.b = dbaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new oq9(this, tLObject, this.a, (byte) 15));
    }
}
