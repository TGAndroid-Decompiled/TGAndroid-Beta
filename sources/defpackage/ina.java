package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ina implements Runnable {
    public final byte a;
    public final epa b;
    public final TLRPC.Message c;
    public final boolean d;

    public ina(epa epaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.c0(message.id);
                epaVar.h0(message.id, z);
                return;
            case 1:
                epaVar.c0(message.id);
                epaVar.h0(message.id, z);
                return;
            default:
                epaVar.f0(message, z);
                return;
        }
    }
}
