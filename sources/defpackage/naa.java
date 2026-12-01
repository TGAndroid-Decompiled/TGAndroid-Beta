package defpackage;

import org.telegram.tgnet.TLRPC;
public final class naa implements Runnable {
    public final byte a;
    public final nca b;
    public final TLRPC.Message c;
    public final boolean d;

    public naa(nca ncaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.c0(message.id);
                ncaVar.h0(message.id, z);
                return;
            case 1:
                ncaVar.c0(message.id);
                ncaVar.h0(message.id, z);
                return;
            default:
                ncaVar.f0(message, z);
                return;
        }
    }
}
