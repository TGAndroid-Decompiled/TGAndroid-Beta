package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class p3b implements RequestDelegate {
    public final byte a;
    public final t4b b;

    public p3b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.p0(tLObject);
                return;
            default:
                t4bVar.q0(tLObject);
                return;
        }
    }
}
