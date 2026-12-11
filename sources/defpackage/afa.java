package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class afa implements RequestDelegate {
    public final Runnable a;
    public final bfa b;

    public afa(bfa bfaVar, Runnable runnable) {
        this.b = bfaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new ep9(this, tLObject, this.a, (byte) 17));
    }
}
