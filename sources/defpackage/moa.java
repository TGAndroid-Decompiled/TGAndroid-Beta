package defpackage;

import org.telegram.tgnet.TLRPC;
public final class moa implements Runnable {
    public final byte a;
    public final epa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public moa(epa epaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.getMessagesController().e4(updates, false);
                cn.g3(new ina(epaVar, message, z, (byte) 1));
                return;
            default:
                epaVar.getMessagesController().e4(updates, false);
                cn.g3(new ina(epaVar, message, z, (byte) 0));
                return;
        }
    }
}
