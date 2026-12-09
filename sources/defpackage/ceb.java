package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ceb implements RequestDelegate {
    public final long a;
    public final glc b;
    public final reb c;

    public ceb(reb rebVar, long j, glc glcVar) {
        this.c = rebVar;
        this.a = j;
        this.b = glcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new g99(this, tLObject, this.a, this.b, (byte) 12));
    }
}
