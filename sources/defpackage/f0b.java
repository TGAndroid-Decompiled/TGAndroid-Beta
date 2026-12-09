package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f0b implements RequestDelegate {
    public final byte a = 1;
    public final h3b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public f0b(h3b h3bVar, long j, long j2, glc glcVar, long j3) {
        this.b = h3bVar;
        this.c = j;
        this.d = j2;
        this.f = glcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                h3b h3bVar = this.b;
                h3bVar.getClass();
                bm.f3(new m0b(h3bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                bm.f3(new m0b(this.b, tLObject, this.c, this.d, (glc) obj, tL_error, this.e));
                return;
        }
    }

    public f0b(h3b h3bVar, de deVar, long j, long j2, long j3) {
        this.b = h3bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
