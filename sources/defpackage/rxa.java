package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rxa implements RequestDelegate {
    public final byte a = 1;
    public final q0b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public rxa(q0b q0bVar, long j, long j2, qic qicVar, long j3) {
        this.b = q0bVar;
        this.c = j;
        this.d = j2;
        this.f = qicVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                q0b q0bVar = this.b;
                q0bVar.getClass();
                pl.e3(new xxa(q0bVar, (qd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                pl.e3(new xxa(this.b, tLObject, this.c, this.d, (qic) obj, tL_error, this.e));
                return;
        }
    }

    public rxa(q0b q0bVar, qd qdVar, long j, long j2, long j3) {
        this.b = q0bVar;
        this.f = qdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
