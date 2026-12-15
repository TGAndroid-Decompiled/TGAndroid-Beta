package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c1b implements RequestDelegate {
    public final byte a = 1;
    public final p4b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public c1b(p4b p4bVar, long j, long j2, qmc qmcVar, long j3) {
        this.b = p4bVar;
        this.c = j;
        this.d = j2;
        this.f = qmcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                p4b p4bVar = this.b;
                p4bVar.getClass();
                bm.f3(new p1b(p4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                bm.f3(new p1b(this.b, tLObject, this.c, this.d, (qmc) obj, tL_error, this.e));
                return;
        }
    }

    public c1b(p4b p4bVar, de deVar, long j, long j2, long j3) {
        this.b = p4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
