package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gnb implements RequestDelegate {
    public final long a;
    public final yvc b;
    public final vnb c;

    public gnb(vnb vnbVar, long j, yvc yvcVar) {
        this.c = vnbVar;
        this.a = j;
        this.b = yvcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new zg9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
