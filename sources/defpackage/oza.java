package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oza implements RequestDelegate {
    public final byte a = 1;
    public final m2b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public oza(m2b m2bVar, long j, long j2, mkc mkcVar, long j3) {
        this.b = m2bVar;
        this.c = j;
        this.d = j2;
        this.f = mkcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                m2b m2bVar = this.b;
                m2bVar.getClass();
                ul.e3(new uza(m2bVar, (wd) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                ul.e3(new uza(this.b, tLObject, this.c, this.d, (mkc) obj, tL_error, this.e));
                return;
        }
    }

    public oza(m2b m2bVar, wd wdVar, long j, long j2, long j3) {
        this.b = m2bVar;
        this.f = wdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
