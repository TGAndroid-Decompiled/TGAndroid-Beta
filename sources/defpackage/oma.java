package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oma implements Runnable {
    public final byte a;
    public final noa b;
    public final TLRPC.Message c;
    public final boolean d;

    public oma(noa noaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.c0(message.id);
                noaVar.h0(message.id, z);
                return;
            case 1:
                noaVar.c0(message.id);
                noaVar.h0(message.id, z);
                return;
            default:
                noaVar.f0(message, z);
                return;
        }
    }
}
