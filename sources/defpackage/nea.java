package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nea implements RequestDelegate {
    public final Runnable a;
    public final oea b;

    public nea(oea oeaVar, Runnable runnable) {
        this.b = oeaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new et9(this, tLObject, this.a, (byte) 16));
    }
}
