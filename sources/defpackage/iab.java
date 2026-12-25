package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iab implements RequestDelegate {
    public final byte a = 1;
    public final ndb b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public iab(ndb ndbVar, long j, long j2, cxc cxcVar, long j3) {
        this.b = ndbVar;
        this.c = j;
        this.d = j2;
        this.f = cxcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                ndb ndbVar = this.b;
                ndbVar.getClass();
                cn.g3(new tab(ndbVar, (ef) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                cn.g3(new tab(this.b, tLObject, this.c, this.d, (cxc) obj, tL_error, this.e));
                return;
        }
    }

    public iab(ndb ndbVar, ef efVar, long j, long j2, long j3) {
        this.b = ndbVar;
        this.f = efVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
