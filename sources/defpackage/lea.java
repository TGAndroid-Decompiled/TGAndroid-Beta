package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lea implements Runnable {
    public final byte a;
    public final tga b;
    public final TLRPC.Updates c;

    public lea(tga tgaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = tgaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                tgaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
