package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tva implements RequestDelegate {
    public final byte a = 1;
    public final sya b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public tva(sya syaVar, long j, long j2, ngc ngcVar, long j3) {
        this.b = syaVar;
        this.c = j;
        this.d = j2;
        this.f = ngcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                sya syaVar = this.b;
                syaVar.getClass();
                hl.d3(new zva(syaVar, (id) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                hl.d3(new zva(this.b, tLObject, this.c, this.d, (ngc) obj, tL_error, this.e));
                return;
        }
    }

    public tva(sya syaVar, id idVar, long j, long j2, long j3) {
        this.b = syaVar;
        this.f = idVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
