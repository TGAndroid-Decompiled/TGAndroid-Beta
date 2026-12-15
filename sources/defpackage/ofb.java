package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ofb implements RequestDelegate {
    public final long a;
    public final i86 b;
    public final egb c;

    public ofb(egb egbVar, long j, i86 i86Var) {
        this.c = egbVar;
        this.a = j;
        this.b = i86Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ea9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
