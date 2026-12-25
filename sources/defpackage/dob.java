package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dob implements RequestDelegate {
    public final long a;
    public final tc6 b;
    public final uob c;

    public dob(uob uobVar, long j, tc6 tc6Var) {
        this.c = uobVar;
        this.a = j;
        this.b = tc6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new th9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
