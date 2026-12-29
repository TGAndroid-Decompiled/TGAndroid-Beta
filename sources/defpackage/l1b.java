package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l1b implements RequestDelegate {
    public final byte a = 1;
    public final v4b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public l1b(v4b v4bVar, long j, long j2, ubf ubfVar, long j3) {
        this.b = v4bVar;
        this.c = j;
        this.d = j2;
        this.f = ubfVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                v4b v4bVar = this.b;
                v4bVar.getClass();
                nm.h3(new d2b(v4bVar, (ze) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                nm.h3(new d2b(this.b, tLObject, this.c, this.d, (ubf) obj, tL_error, this.e));
                return;
        }
    }

    public l1b(v4b v4bVar, ze zeVar, long j, long j2, long j3) {
        this.b = v4bVar;
        this.f = zeVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
