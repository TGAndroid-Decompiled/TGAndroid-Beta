package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jda implements Runnable {
    public final byte a;
    public final ifa b;
    public final TLRPC.Message c;
    public final boolean d;

    public jda(ifa ifaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.c0(message.id);
                ifaVar.h0(message.id, z);
                return;
            case 1:
                ifaVar.c0(message.id);
                ifaVar.h0(message.id, z);
                return;
            default:
                ifaVar.f0(message, z);
                return;
        }
    }
}
