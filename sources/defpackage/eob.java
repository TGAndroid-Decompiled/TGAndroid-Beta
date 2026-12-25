package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eob implements RequestDelegate {
    public final long a;
    public final cxc b;
    public final uob c;

    public eob(uob uobVar, long j, cxc cxcVar) {
        this.c = uobVar;
        this.a = j;
        this.b = cxcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cn.g3(new th9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
