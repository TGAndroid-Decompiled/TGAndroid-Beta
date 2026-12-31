package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class d8b implements RequestDelegate {
    public final byte a;
    public final long b;
    public final t8b c;
    public final yjf d;

    public d8b(t8b t8bVar, long j, yjf yjfVar, byte b) {
        this.a = b;
        this.c = t8bVar;
        this.b = j;
        this.d = yjfVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                pm.h3(new a69(this, tLObject, this.b, (l36) this.d, (byte) 11));
                return;
            default:
                pm.h3(new a69(this, tLObject, this.b, this.d, (byte) 12));
                return;
        }
    }
}
