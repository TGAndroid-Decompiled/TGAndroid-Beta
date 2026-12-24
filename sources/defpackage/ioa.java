package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ioa implements Runnable {
    public final byte a;
    public final eqa b;
    public final TLRPC.Message c;
    public final boolean d;

    public ioa(eqa eqaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.c0(message.id);
                eqaVar.h0(message.id, z);
                return;
            case 1:
                eqaVar.c0(message.id);
                eqaVar.h0(message.id, z);
                return;
            default:
                eqaVar.f0(message, z);
                return;
        }
    }
}
