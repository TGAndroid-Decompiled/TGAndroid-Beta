package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cpb implements RequestDelegate {
    public final long a;
    public final se6 b;
    public final upb c;

    public cpb(upb upbVar, long j, se6 se6Var) {
        this.c = upbVar;
        this.a = j;
        this.b = se6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new ti9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
