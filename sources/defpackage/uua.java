package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uua implements RequestDelegate {
    public final byte a = 1;
    public final sxa b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public uua(sxa sxaVar, long j, long j2, rfc rfcVar, long j3) {
        this.b = sxaVar;
        this.c = j;
        this.d = j2;
        this.f = rfcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                sxa sxaVar = this.b;
                sxaVar.getClass();
                hm.c3(new bva(sxaVar, (ie) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                hm.c3(new bva(this.b, tLObject, this.c, this.d, (rfc) obj, tL_error, this.e));
                return;
        }
    }

    public uua(sxa sxaVar, ie ieVar, long j, long j2, long j3) {
        this.b = sxaVar;
        this.f = ieVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
