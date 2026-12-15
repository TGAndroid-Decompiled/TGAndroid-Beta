package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g1b implements RequestDelegate {
    public final byte a = 1;
    public final t4b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public g1b(t4b t4bVar, long j, long j2, zmc zmcVar, long j3) {
        this.b = t4bVar;
        this.c = j;
        this.d = j2;
        this.f = zmcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                t4b t4bVar = this.b;
                t4bVar.getClass();
                bm.f3(new t1b(t4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                bm.f3(new t1b(this.b, tLObject, this.c, this.d, (zmc) obj, tL_error, this.e));
                return;
        }
    }

    public g1b(t4b t4bVar, de deVar, long j, long j2, long j3) {
        this.b = t4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
