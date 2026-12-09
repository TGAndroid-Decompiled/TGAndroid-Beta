package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ifa implements RequestDelegate {
    public final Runnable a;
    public final jfa b;

    public ifa(jfa jfaVar, Runnable runnable) {
        this.b = jfaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new zt9(this, tLObject, this.a, (byte) 16));
    }
}
