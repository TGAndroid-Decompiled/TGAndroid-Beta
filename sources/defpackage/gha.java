package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gha implements RequestDelegate {
    public final Runnable a;
    public final hha b;

    public gha(hha hhaVar, Runnable runnable) {
        this.b = hhaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new e49(this, tLObject, this.a, (byte) 28));
    }
}
