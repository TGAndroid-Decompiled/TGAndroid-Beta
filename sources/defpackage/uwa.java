package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uwa implements RequestDelegate {
    public final byte a = 1;
    public final tza b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public uwa(tza tzaVar, long j, long j2, phc phcVar, long j3) {
        this.b = tzaVar;
        this.c = j;
        this.d = j2;
        this.f = phcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                tza tzaVar = this.b;
                tzaVar.getClass();
                gl.d3(new axa(tzaVar, (hd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                gl.d3(new axa(this.b, tLObject, this.c, this.d, (phc) obj, tL_error, this.e));
                return;
        }
    }

    public uwa(tza tzaVar, hd hdVar, long j, long j2, long j3) {
        this.b = tzaVar;
        this.f = hdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
