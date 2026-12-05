package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fza implements RequestDelegate {
    public final byte a = 1;
    public final d2b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public fza(d2b d2bVar, long j, long j2, fkc fkcVar, long j3) {
        this.b = d2bVar;
        this.c = j;
        this.d = j2;
        this.f = fkcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                d2b d2bVar = this.b;
                d2bVar.getClass();
                pl.e3(new lza(d2bVar, (qd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                pl.e3(new lza(this.b, tLObject, this.c, this.d, (fkc) obj, tL_error, this.e));
                return;
        }
    }

    public fza(d2b d2bVar, qd qdVar, long j, long j2, long j3) {
        this.b = d2bVar;
        this.f = qdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
