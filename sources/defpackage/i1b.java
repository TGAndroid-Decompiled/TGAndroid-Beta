package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i1b implements RequestDelegate {
    public final byte a = 1;
    public final v4b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public i1b(v4b v4bVar, long j, long j2, cnc cncVar, long j3) {
        this.b = v4bVar;
        this.c = j;
        this.d = j2;
        this.f = cncVar;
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
                bm.f3(new v1b(v4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                bm.f3(new v1b(this.b, tLObject, this.c, this.d, (cnc) obj, tL_error, this.e));
                return;
        }
    }

    public i1b(v4b v4bVar, de deVar, long j, long j2, long j3) {
        this.b = v4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
