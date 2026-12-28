package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rza implements RequestDelegate {
    public final byte a = 1;
    public final c3b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public rza(c3b c3bVar, long j, long j2, d8f d8fVar, long j3) {
        this.b = c3bVar;
        this.c = j;
        this.d = j2;
        this.f = d8fVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                c3b c3bVar = this.b;
                c3bVar.getClass();
                nm.h3(new h0b(c3bVar, (ze) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                nm.h3(new h0b(this.b, tLObject, this.c, this.d, (d8f) obj, tL_error, this.e));
                return;
        }
    }

    public rza(c3b c3bVar, ze zeVar, long j, long j2, long j3) {
        this.b = c3bVar;
        this.f = zeVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
