package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hbb implements RequestDelegate {
    public final byte a = 1;
    public final meb b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public hbb(meb mebVar, long j, long j2, kyc kycVar, long j3) {
        this.b = mebVar;
        this.c = j;
        this.d = j2;
        this.f = kycVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                meb mebVar = this.b;
                mebVar.getClass();
                cn.g3(new sbb(mebVar, (ef) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                cn.g3(new sbb(this.b, tLObject, this.c, this.d, (kyc) obj, tL_error, this.e));
                return;
        }
    }

    public hbb(meb mebVar, ef efVar, long j, long j2, long j3) {
        this.b = mebVar;
        this.f = efVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
