package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k3b implements RequestDelegate {
    public final byte a = 1;
    public final o6b b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public k3b(o6b o6bVar, long j, long j2, cqc cqcVar, long j3) {
        this.b = o6bVar;
        this.c = j;
        this.d = j2;
        this.f = cqcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                o6b o6bVar = this.b;
                o6bVar.getClass();
                bm.g3(new v3b(o6bVar, (de) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                bm.g3(new v3b(this.b, tLObject, this.c, this.d, (cqc) obj, tL_error, this.e));
                return;
        }
    }

    public k3b(o6b o6bVar, de deVar, long j, long j2, long j3) {
        this.b = o6bVar;
        this.f = deVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
