package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qxa implements RequestDelegate {
    public final byte a = 1;
    public final p0b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public qxa(p0b p0bVar, long j, long j2, pic picVar, long j3) {
        this.b = p0bVar;
        this.c = j;
        this.d = j2;
        this.f = picVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                p0b p0bVar = this.b;
                p0bVar.getClass();
                ol.d3(new wxa(p0bVar, (pd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                ol.d3(new wxa(this.b, tLObject, this.c, this.d, (pic) obj, tL_error, this.e));
                return;
        }
    }

    public qxa(p0b p0bVar, pd pdVar, long j, long j2, long j3) {
        this.b = p0bVar;
        this.f = pdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
