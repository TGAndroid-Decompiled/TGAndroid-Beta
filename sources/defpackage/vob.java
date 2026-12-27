package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vob implements RequestDelegate {
    public final long a;
    public final oc6 b;
    public final npb c;

    public vob(npb npbVar, long j, oc6 oc6Var) {
        this.c = npbVar;
        this.a = j;
        this.b = oc6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new ni9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
