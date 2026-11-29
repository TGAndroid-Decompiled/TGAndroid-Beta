package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class baa implements RequestDelegate {
    public final Runnable a;
    public final caa b;

    public baa(caa caaVar, Runnable runnable) {
        this.b = caaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new cu9(this, tLObject, this.a, (byte) 9));
    }
}
