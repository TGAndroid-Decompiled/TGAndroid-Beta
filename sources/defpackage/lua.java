package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lua implements RequestDelegate {
    public final byte a = 1;
    public final kxa b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public lua(kxa kxaVar, long j, long j2, gfc gfcVar, long j3) {
        this.b = kxaVar;
        this.c = j;
        this.d = j2;
        this.f = gfcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                kxa kxaVar = this.b;
                kxaVar.getClass();
                gl.d3(new rua(kxaVar, (hd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                gl.d3(new rua(this.b, tLObject, this.c, this.d, (gfc) obj, tL_error, this.e));
                return;
        }
    }

    public lua(kxa kxaVar, hd hdVar, long j, long j2, long j3) {
        this.b = kxaVar;
        this.f = hdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
