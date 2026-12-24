package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dpb implements RequestDelegate {
    public final long a;
    public final kyc b;
    public final upb c;

    public dpb(upb upbVar, long j, kyc kycVar) {
        this.c = upbVar;
        this.a = j;
        this.b = kycVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new ti9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
