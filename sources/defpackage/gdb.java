package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gdb implements RequestDelegate {
    public final long a;
    public final mkc b;
    public final vdb c;

    public gdb(vdb vdbVar, long j, mkc mkcVar) {
        this.c = vdbVar;
        this.a = j;
        this.b = mkcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new b89(this, tLObject, this.a, this.b, (byte) 12));
    }
}
