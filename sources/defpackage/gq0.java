package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gq0 implements RequestDelegate {
    public final byte a;
    public final kyc b;
    public final kyc c;

    public gq0(kyc kycVar, kyc kycVar2, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = kycVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cn.g3(new o57(tL_error, this.b, this.c));
                return;
            default:
                cn.g3(new om7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
