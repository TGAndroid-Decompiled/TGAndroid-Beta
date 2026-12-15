package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f1b implements RequestDelegate {
    public final byte a = 1;
    public final s4b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public f1b(s4b s4bVar, long j, long j2, xmc xmcVar, long j3) {
        this.b = s4bVar;
        this.c = j;
        this.d = j2;
        this.f = xmcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                s4b s4bVar = this.b;
                s4bVar.getClass();
                bm.f3(new s1b(s4bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                bm.f3(new s1b(this.b, tLObject, this.c, this.d, (xmc) obj, tL_error, this.e));
                return;
        }
    }

    public f1b(s4b s4bVar, de deVar, long j, long j2, long j3) {
        this.b = s4bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
