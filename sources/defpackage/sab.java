package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sab implements RequestDelegate {
    public final byte a = 1;
    public final geb b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public sab(geb gebVar, long j, long j2, qhe qheVar, long j3) {
        this.b = gebVar;
        this.c = j;
        this.d = j2;
        this.f = qheVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                geb gebVar = this.b;
                gebVar.getClass();
                an.h3(new lbb(gebVar, (df) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                an.h3(new lbb(this.b, tLObject, this.c, this.d, (qhe) obj, tL_error, this.e));
                return;
        }
    }

    public sab(geb gebVar, df dfVar, long j, long j2, long j3) {
        this.b = gebVar;
        this.f = dfVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
