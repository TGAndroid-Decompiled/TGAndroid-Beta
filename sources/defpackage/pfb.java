package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pfb implements RequestDelegate {
    public final long a;
    public final cnc b;
    public final egb c;

    public pfb(egb egbVar, long j, cnc cncVar) {
        this.c = egbVar;
        this.a = j;
        this.b = cncVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ea9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
