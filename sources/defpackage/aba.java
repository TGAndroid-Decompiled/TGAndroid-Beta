package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class aba implements RequestDelegate {
    public final Runnable a;
    public final bba b;

    public aba(bba bbaVar, Runnable runnable) {
        this.b = bbaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        pm.h3(new yy8(this, tLObject, this.a, (byte) 28));
    }
}
