package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lca implements Runnable {
    public final byte a;
    public final kea b;
    public final TLRPC.Message c;
    public final boolean d;

    public lca(kea keaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.c0(message.id);
                keaVar.h0(message.id, z);
                return;
            case 1:
                keaVar.c0(message.id);
                keaVar.h0(message.id, z);
                return;
            default:
                keaVar.f0(message, z);
                return;
        }
    }
}
