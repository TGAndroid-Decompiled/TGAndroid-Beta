package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tea implements Runnable {
    public final byte a;
    public final tga b;
    public final TLRPC.Message c;
    public final boolean d;

    public tea(tga tgaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.c0(message.id);
                tgaVar.h0(message.id, z);
                return;
            case 1:
                tgaVar.c0(message.id);
                tgaVar.h0(message.id, z);
                return;
            default:
                tgaVar.f0(message, z);
                return;
        }
    }
}
