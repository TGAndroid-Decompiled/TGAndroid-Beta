package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fnb implements RequestDelegate {
    public final long a;
    public final md6 b;
    public final vnb c;

    public fnb(vnb vnbVar, long j, md6 md6Var) {
        this.c = vnbVar;
        this.a = j;
        this.b = md6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new zg9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
